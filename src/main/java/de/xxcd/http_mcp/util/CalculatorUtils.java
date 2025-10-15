package de.xxcd.http_mcp.util;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

/**
 * 计算器工具类
 */
public class CalculatorUtils {

    /**
     * 默认保留小数点位数
     */
    private static final int DEFAULT_SCALE = 2 ;

    /**
     * 默认精度
     */
    private static final  int DEFAULT_PRECISION = 10;

    /**
     * 获取保留小数点位数
     * @param round 保留小数点位数
     * @return int
     */
    public static int getScale(Integer round){
        return (round != null && round > 0) ? round : DEFAULT_SCALE;
    }

    /**
     * 获取 MathContext 对象
     * @param round 保留小数点位数
     * @return MathContext
     */
    public static MathContext getMathContext(int round){
        return new MathContext((round+DEFAULT_PRECISION), RoundingMode.HALF_UP);
    }

    /**
     * 指定 BigDecimal 保留小数点位数
     * @param bigDecimal BigDecimal 对象
     * @param round 保留小数点位数
     * @return double
     */
    public static double specifyRound(BigDecimal bigDecimal, int round){
        return bigDecimal.setScale(round,RoundingMode.HALF_UP).doubleValue();
    }

    /**
     * 验证指数是否为 null，如果为 null 则返回 0
     * @param index 指数
     * @return int
     */
    public static int verificationIndex(Integer index){
        return index != null ? index : 0;
    }

    /**
     * 计算平方根
     * @param bigDecimal 需要计算平方根的数值
     * @param mathContext 计算精度
     * @return  BigDecimal
     */
    public static BigDecimal sqrt(BigDecimal bigDecimal, MathContext mathContext){

        if(bigDecimal.signum() == 0) return BigDecimal.ZERO;

        // 牛顿迭代法计算平方根
        BigDecimal two = BigDecimal.valueOf(2);

        // 初始值
        BigDecimal result = new BigDecimal(Math.sqrt(bigDecimal.doubleValue()), mathContext);

        BigDecimal eps = BigDecimal.ONE.movePointLeft(mathContext.getPrecision());

        // 计算迭代次数上限，防止死循环，多加10次迭代
        int max = mathContext.getPrecision() + 10;

        // 保存上一个结果
        BigDecimal temp;

        for (int i = 0; i < max; i++) {

            temp = result;
            // 牛顿迭代公式, result = (result + bigDecimal / result) / 2
            result = result.add(bigDecimal.divide(result,mathContext),mathContext).divide(two,mathContext);

            // 如果结果收敛，跳出循环
            if(result.subtract(temp).abs().compareTo(eps) <= 0) break;

        }


        return result;
    }

}
