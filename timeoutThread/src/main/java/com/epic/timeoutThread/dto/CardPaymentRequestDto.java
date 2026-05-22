package com.epic.timeoutThread.dto;

import lombok.Data;

@Data
public class CardPaymentRequestDto {
    private String cardNumber; //To account No
    private String tranAmount; // Amount Field 04
    private String tranCurrency; // 144
    private String traceNumber; // Stan
    private String tranDateTime; // current datetime in MMDDhhmmss format
    private String crdr; //for inward CR
    private String cbSeqNumber;//Need to check
    private String tranDescription; // reference Tag 12

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();
//        sb.append("Transaction EsbFundTransferRequest {").append("\n")
//                .append("  cardNumber " + ":  ").append(CommonUtil.maskExceptLastN(cardNumber, 4) + ",").append("\n")
//                .append("  tranAmount " + ":  ").append(tranAmount + ",").append("\n")
//                .append("  tranCurrency " + ":  ").append(tranCurrency + ",").append("\n")
//                .append("  traceNumber " + ":  ").append(traceNumber + ",").append("\n")
//                .append("  tranDateTime " + ":  ").append(tranDateTime + ",").append("\n")
//                .append("  crdr " + ":  ").append(crdr + ",").append("\n")
//                .append("  cbSeqNumber " + ":  ").append(cbSeqNumber + ",").append("\n")
//                .append("  tranDescription " + ":  ").append(tranDescription + ",").append("\n");
        return sb.toString();

    }
}
