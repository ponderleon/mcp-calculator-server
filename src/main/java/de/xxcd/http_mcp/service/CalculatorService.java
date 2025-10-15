package de.xxcd.http_mcp.service;

/**
 *  计算器服务接口
 */
public interface CalculatorService {

    /**
     * 将数值进行相加
     * @param a 数值1
     * @param b 数值2
     * @param round 数值保留小数点位数
     * @return double
     */
    double add(double a,double b,Integer round);

    /**
     * 将数值进行相减
     * @param a 数值1
     * @param b 数值2
     * @param round 数值保留小数点位数
     * @return double
     */
    double sub(double a,double b,Integer round);

    /**
     * 将数值进行相乘
     * @param a 数值1
     * @param b 数值2
     * @param round 数值保留小数点位数
     * @return double
     */
    double mul(double a, double b, Integer round);

    /**
     * 将数值进行相除
     * @param a 数值1
     * @param b 数值2
     * @param round 数值保留小数点位数
     * @return double
     */
    double div(double a,double b,Integer round);

    /**
     * 将数值进行幂运算
     * @param a 数值1
     * @param b 数值2
     * @param round 数值保留小数点位数
     * @return double
     */
    double pow(double a,Integer b,Integer round);

    /**
     * 将数值进行开根号
     * @param a 数值
     * @param round 数值保留小数点位数
     * @return double
     */
    double sqrt(double a,Integer round);
}
