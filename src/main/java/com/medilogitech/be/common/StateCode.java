package com.medilogitech.be.common;

import org.springframework.http.HttpStatus;

/*******************************
 * 상태공통코드
 *******************************/
public class StateCode {


    /**
     * API State Code
     */
    public final static String SUCCESS = "1000";
    public final static String ERR_GENERAL = "2000";
    public final static String ERR_DUPLICATE = "2001";               // 중복자료 체크
    public final static String ERR_SQL = "2002";                     // SQL 체크
    public final static String ERR_BAD_REQUEST = "2400";             // Bad Request
    public final static String ERR_NOT_INQUIRY_VALUE = "2401";       // 검색 조건 누락체크
    public final static String ERR_NOT_EXISTS = "2403";              // 조회 자료 체크
    public final static String ERR_PRIOR_NOT_EXISTS = "2404";        // 상위 자료체크
    public final static String ERR_NOT_ALLOWED = "2405";             // 권한 체크
    public final static String ERR_NOT_FOUND = "2406";               // not found
    public final static String ERR_WITHDRAWAL_MEMBER = "2407";       // 탈퇴 회원
    public final static String ERR_REQUEST_BODY_NOT_VALID = "2408";  // Request Body content not valid.
    public final static String ERR_UNAUTHORIZED = "2409";            // Unauthorized
    public final static String ERR_BAD_CREDENTIAL = "2410";          // bad credential
    public final static String ERR_APP_VERSION = "2411";             // application version not valid
    public final static String ERR_TOKEN_NOT_VALID = "2412";         // token not valid
    public final static String ERR_TOKEN_EXPIRED = "2413";           // token expired
    public final static String ERR_SUSPENSION_MEMBER = "2414";       // 정지 회원
    public final static String ERR_FIREBASE = "2415";                // Firebase 에러
    public final static String ERR_INTERNAL_SERVER = "2416";         // internal server 에러
    public final static String ERR_KSD_AREA = "2417";                // 광역 시도 구분 (지역 설정 시 상세 주소 선택 필요)

    public final static String ERR_INVALID_DOC_ID = "2418";           // Invalid chat doc_id
    public final static String ERR_UNAUTHORIZED_CHAT_REQUEST = "2419";// unauthorized chat request
    public final static String ERR_SELLER_NOT_EXISTS = "2420";        // seller not exists
    public final static String ERR_BUYER_NOT_EXISTS = "2421";         // buyer not exists
    public final static String ERR_GOODS_NOT_EXISTS = "2422";         // goods not exists
    public final static String ERR_DOC_ID_EXISTS = "2423";            // document ID already exists
    public final static String ERR_INVALID_CHAT_TYPE = "2424";        // invalid chat list type
    public final static String ERR_FAILE_TO_GET_LAST_MSG = "2425";    // failed to get last_msg
    public final static String ERR_FAILE_TO_ADD_MSG = "2426";         // failed to add message
    public final static String ERR_INVALID_CHAT_REQUEST = "2427";     // invalid chat request
    public final static String ERR_DOC_ID_NOT_EXISTS = "2428";        // chat_id not exists
    public final static String ERR_CHAT_ROOM_ALREADY_EXISTS = "2429"; // chat room already exists
    public final static String ERR_INVALID_CHAT_ROOM_COUNT = "2430";  // invalid chat room count
    public final static String ERR_INVALID_CHAT_ROOM_PARTICIPANTS = "2431"; // invalid chat room participants
    public final static String ERR_INVALID_USER_AGE = "2432";         // invalid user age
    public final static String ERR_BLOCKED_USER = "2433";             // blocked user

}
