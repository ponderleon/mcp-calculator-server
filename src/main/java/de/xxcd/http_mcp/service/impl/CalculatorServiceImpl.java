package de.xxcd.http_mcp.service.impl;

import de.xxcd.http_mcp.service.CalculatorService;
import de.xxcd.http_mcp.util.CalculatorUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class CalculatorServiceImpl implements CalculatorService{

    // 日志
    private static final Logger log = LoggerFactory.getLogger(CalculatorService.class);


    /**
     * 将数值进行相加
     * @param a 数值1
     * @param b 数值2
     * @param round 数值保留小数点位数
     * @return double
     */
    @Tool(name = "calculator_add",description = "进行加法运算")
    @Override
    public double add(@ToolParam(description = "第一个数值") double a,
                      @ToolParam(description = "第二个数值") double b,
                      @ToolParam(required = false,description = "数值保留的小数点位数") Integer round){

        // 打印日志
        log.info("calculator_add工具被调用，参数a: {} , 参数b: {}, 参数round: {}" ,a,b,round);

        // 获取相加结果，并保留指定小数点位数，默认保留两位小数，使用四舍五入模式
        int scale = CalculatorUtils.getScale(round);

        // 将 double 转为 BigDecimal 进行计算，避免精度问题
        BigDecimal result = BigDecimal.valueOf(a).add(BigDecimal.valueOf(b), CalculatorUtils.getMathContext(scale));

        return CalculatorUtils.specifyRound(result,round);
    }

    /**
     * 将数值进行相减
     * @param a 数值1
     * @param b 数值2
     * @param round 数值保留小数点位数
     * @return double
     */
    @Tool(name = "calculator_div",description = "进行除法运算")
    @Override
    public double div(@ToolParam(description = "第一个数值") double a,
                      @ToolParam(description = "第二个数值") double b,
                      @ToolParam(required = false,description = "数值保留的小数点位数") Integer round){

        // 打印日志
        log.info("calculator_div工具被调用，参数a: {} , 参数b: {}, 参数round: {}" ,a,b,round);

        // 除数不能为0
        if(b == 0.0 ){
            throw new IllegalArgumentException("除数不能为0");
        }

        // 默认保留两位小数
        int scale = CalculatorUtils.getScale(round) ;

        // 将 double 转为 BigDecimal 进行计算，避免精度问题
        BigDecimal result = BigDecimal.valueOf(a).divide(BigDecimal.valueOf(b), CalculatorUtils.getMathContext(scale));

        return CalculatorUtils.specifyRound(result,round);
    }


    /**
     * 将数值进行幂运算
     * @param a 数值1
     * @param b 数值2
     * @param round 数值保留小数点位数
     * @return double
     */
    @Tool(name = "calculator_pow",description = "进行幂运算")
    @Override
    public double pow(@ToolParam(description = "第一个参数，底数") double a,
                      @ToolParam(description = "第二个参数，指数") Integer b,
                      @ToolParam(required = false,description = "数值保留的小数位数") Integer round) {

        // 打印日志
        log.info("calculator_pow工具被调用，参数a: {} , 参数b: {}, 参数round: {}" ,a,b,round);

        int scale = CalculatorUtils.getScale(round);

        int temp = CalculatorUtils.verificationIndex(b);

        // 将 double 转为 BigDecimal 进行计算，避免精度问题
        BigDecimal result = BigDecimal.valueOf(a).pow(temp, CalculatorUtils.getMathContext(scale));

        return CalculatorUtils.specifyRound(result,round);
    }

    /**
     * 将数值进行开根号
     * @param a 数值
     * @param round 数值保留小数点位数
     * @return double
     */
    @Tool(name = "calculator_sqrt",description = "将数值进行开根号，a >= 0")
    @Override
    public double sqrt(@ToolParam(description = "开根号的数值，要求a >= 0") double a,
                       @ToolParam(required = false, description = "数值保留的小数位数") Integer round) {
        // 打印日志
        log.info("calculator_sqrt工具被调用，参数a: {} ,  参数round: {}" ,a,round);

        if(a < 0){
            throw new IllegalArgumentException("开根号的数值需要大于等于0");
        }

        int scale = CalculatorUtils.getScale(round);


        // 将 double 转为 BigDecimal 进行计算，避免精度问题
        BigDecimal result = BigDecimal.valueOf(a).sqrt(CalculatorUtils.getMathContext(scale));


        return CalculatorUtils.specifyRound(result,round);
    }

    /**
     * 将数值进行相减
     * @param a 数值1
     * @param b 数值2
     * @param round 数值保留小数点位数
     * @return double
     */
    @Tool(name = "calculator_sub",description = "进行减法运算")
    @Override
    public double sub(@ToolParam(description = "第一个参数值") double a,
                      @ToolParam(description = "第二个参数值") double b,
                      @ToolParam(required= false,description = "数值保留的小数位数") Integer round){

        // 打印日志
        log.info("calculator_sub工具被调用，参数a: {} , 参数b: {}, 参数round: {}" ,a,b,round);

        // 默认保留两位小数
        int scale = CalculatorUtils.getScale(round);

        // 将 double 转为 BigDecimal 进行计算，避免精度问题
        BigDecimal result = BigDecimal.valueOf(a).subtract(BigDecimal.valueOf(b), CalculatorUtils.getMathContext(scale));


        return CalculatorUtils.specifyRound(result,round);
    }


    /**
     * 将数值进行相乘
     * @param a 数值1
     * @param b 数值2
     * @param round 数值保留小数点位数
     * @return double
     */
    @Tool(name = "calculator_mul",description = "进行乘法运算")
    @Override
    public double mul(@ToolParam(description = "第一个参数值") double a,
                      @ToolParam(description = "第二个参数值") double b,
                      @ToolParam(required = false,description = "数值保留的小数位数") Integer round){

        // 打印日志
        log.info("calculator_mul工具被调用，参数a: {} , 参数b: {}, 参数round: {}" ,a,b,round);

        // 默认保留两位小数
        int scale = CalculatorUtils.getScale(round);

        // 将 double 转为 BigDecimal 进行计算，避免精度问题
        BigDecimal result = BigDecimal.valueOf(a).multiply(BigDecimal.valueOf(b), CalculatorUtils.getMathContext(scale));

        return CalculatorUtils.specifyRound(result,round);
    }

}
