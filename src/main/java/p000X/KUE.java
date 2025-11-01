package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.zero.cms.ZeroCmsUtil;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KUE implements Runnable {
    public static final String __redex_internal_original_name = "DialtoneManualSwitcherController$1$2";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ JPW A01;

    public KUE(Context context, JPW jpw) {
        this.A01 = jpw;
        this.A00 = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0203  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        String str;
        String strA04;
        ZeroCmsUtil zeroCmsUtilA12;
        String string;
        String str2;
        String strA042;
        ZeroCmsUtil zeroCmsUtilA122;
        String string2;
        String str3;
        String strA043;
        ZeroCmsUtil zeroCmsUtilA123;
        String string3;
        String str4;
        long j;
        String strA044;
        ZeroCmsUtil zeroCmsUtilA124;
        String strA0f;
        String str5;
        String strA045;
        ZeroCmsUtil zeroCmsUtilA125;
        String string4;
        String str6;
        String strA046;
        ZeroCmsUtil zeroCmsUtilA126;
        String string5;
        String str7;
        JPW jpw = this.A01;
        C42039JuN c42039JuN = jpw.A01;
        FbUserSession fbUserSession = jpw.A00;
        if ((!C42039JuN.A0F(c42039JuN) && !AbstractC93734aB.A0t(c42039JuN.A0L).A05("autoflex_paid_mode_banner")) || (str = c42039JuN.A0T) == null || c42039JuN.A04 == null) {
            return;
        }
        ViewOnClickListenerC42235Jzs viewOnClickListenerC42235Jzs = new ViewOnClickListenerC42235Jzs(str, this, 0);
        c42039JuN.A0A.get();
        Context context = this.A00;
        CallerContext callerContext = C42039JuN.A0W;
        View.OnClickListener onClickListener = c42039JuN.A04.A0N;
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        Activity activity = (Activity) context;
        if (AbstractC57752iI.A00(str, "wifi_banner")) {
            zeroCmsUtilA12 = AbstractC36435HSq.A12(C41878Jqy.A02);
            string = activity.getString(2132021767);
            str2 = "dismiss_wifi_banner_bottom_sheet_title";
        } else {
            if (!AbstractC57752iI.A00(str, "autoflex_paid_mode_banner")) {
                strA04 = "";
                if (!AbstractC57752iI.A00(str, "wifi_banner")) {
                    zeroCmsUtilA122 = AbstractC36435HSq.A12(C41878Jqy.A02);
                    string2 = activity.getString(2132021766);
                    str3 = "dismiss_wifi_banner_bottom_sheet_body";
                } else {
                    if (!AbstractC57752iI.A00(str, "autoflex_paid_mode_banner")) {
                        strA042 = "";
                        if (AbstractC57752iI.A00(str, "wifi_banner")) {
                            zeroCmsUtilA123 = AbstractC36435HSq.A12(C41878Jqy.A02);
                            string3 = activity.getString(2132021771);
                            str4 = "dismiss_wifi_banner_snooze_action_title";
                        } else {
                            if (!AbstractC57752iI.A00(str, "autoflex_paid_mode_banner")) {
                                strA043 = "";
                                j = 30;
                                if (!AbstractC57752iI.A00(str, "wifi_banner") && !AbstractC57752iI.A00(str, "autoflex_paid_mode_banner")) {
                                    j = 0;
                                }
                                if (!AbstractC57752iI.A00(str, "wifi_banner")) {
                                    zeroCmsUtilA124 = AbstractC36435HSq.A12(C41878Jqy.A02);
                                    strA0f = C18O.A0f(activity, Long.valueOf(j), 2132021770);
                                    str5 = "dismiss_wifi_banner_snooze_action_body";
                                } else {
                                    if (!AbstractC57752iI.A00(str, "autoflex_paid_mode_banner")) {
                                        strA044 = "";
                                        if (AbstractC57752iI.A00(str, "wifi_banner")) {
                                            zeroCmsUtilA125 = AbstractC36435HSq.A12(C41878Jqy.A02);
                                            string4 = activity.getString(2132021769);
                                            str6 = "dismiss_wifi_banner_mobile_center_action_title";
                                        } else {
                                            if (!AbstractC57752iI.A00(str, "autoflex_paid_mode_banner")) {
                                                strA045 = "";
                                                if (!AbstractC57752iI.A00(str, "wifi_banner")) {
                                                    zeroCmsUtilA126 = AbstractC36435HSq.A12(C41878Jqy.A02);
                                                    string5 = activity.getString(2132021768);
                                                    str7 = "dismiss_wifi_banner_mobile_center_action_body";
                                                } else {
                                                    if (!AbstractC57752iI.A00(str, "autoflex_paid_mode_banner")) {
                                                        strA046 = "";
                                                        JYR jyrA00 = AbstractC41811Jo4.A00(c41681s6A0L).A00(activity);
                                                        I0d i0dA00 = JCH.A00(c41681s6A0L);
                                                        I1E i1eA00 = JCF.A00(c41681s6A0L);
                                                        i1eA00.A0s(strA045);
                                                        AbstractC42040JuP.A0E(SY2.AHy, i1eA00, JCI.A00(c41681s6A0L));
                                                        i1eA00.A02 = onClickListener;
                                                        C37934I1e c37934I1e = new C37934I1e();
                                                        c37934I1e.A02 = strA046;
                                                        i1eA00.A04 = c37934I1e;
                                                        i1eA00.A00 = 5;
                                                        C40599JKq c40599JKq = new C40599JKq(i1eA00);
                                                        I1E i1eA002 = JCF.A00(c41681s6A0L);
                                                        i1eA002.A0s(strA043);
                                                        AbstractC42040JuP.A0E(SY2.A5m, i1eA002, JCI.A00(c41681s6A0L));
                                                        i1eA002.A02 = viewOnClickListenerC42235Jzs;
                                                        C37934I1e c37934I1e2 = new C37934I1e();
                                                        c37934I1e2.A02 = strA044;
                                                        i1eA002.A04 = c37934I1e2;
                                                        i1eA002.A00 = 5;
                                                        jyrA00.A0C = i0dA00.A0Q(ImmutableList.m412of((Object) c40599JKq, (Object) new C40599JKq(i1eA002)));
                                                        C38652ITt c38652ITt = new C38652ITt();
                                                        IGB igb = new IGB(c38652ITt, c41681s6A0L, 0, 0);
                                                        String[] strArr = {"fbUserSession", "headerDescription", "headerTitle"};
                                                        igb.A03 = strArr;
                                                        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
                                                        igb.A02 = bitSetA1D;
                                                        igb.A00 = c38652ITt;
                                                        igb.A01 = c41681s6A0L;
                                                        bitSetA1D.clear();
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        c38652ITt.A00 = fbUserSession;
                                                        bitSetA1D.set(0);
                                                        c38652ITt.A02 = strA04;
                                                        bitSetA1D.set(2);
                                                        c38652ITt.A01 = strA042;
                                                        AbstractC93744aC.A1G(igb, bitSetA1D, strArr, 1, 3);
                                                        jyrA00.A0F = igb.A00;
                                                        jyrA00.A01(callerContext).A02();
                                                    }
                                                    zeroCmsUtilA126 = AbstractC36435HSq.A12(C41878Jqy.A02);
                                                    string5 = activity.getString(2132021756);
                                                    str7 = "dismiss_autoflex_data_banner_mobile_center_action_body";
                                                }
                                                strA046 = zeroCmsUtilA126.A04(fbUserSession, str7, string5);
                                                JYR jyrA002 = AbstractC41811Jo4.A00(c41681s6A0L).A00(activity);
                                                I0d i0dA002 = JCH.A00(c41681s6A0L);
                                                I1E i1eA003 = JCF.A00(c41681s6A0L);
                                                i1eA003.A0s(strA045);
                                                AbstractC42040JuP.A0E(SY2.AHy, i1eA003, JCI.A00(c41681s6A0L));
                                                i1eA003.A02 = onClickListener;
                                                C37934I1e c37934I1e3 = new C37934I1e();
                                                c37934I1e3.A02 = strA046;
                                                i1eA003.A04 = c37934I1e3;
                                                i1eA003.A00 = 5;
                                                C40599JKq c40599JKq2 = new C40599JKq(i1eA003);
                                                I1E i1eA0022 = JCF.A00(c41681s6A0L);
                                                i1eA0022.A0s(strA043);
                                                AbstractC42040JuP.A0E(SY2.A5m, i1eA0022, JCI.A00(c41681s6A0L));
                                                i1eA0022.A02 = viewOnClickListenerC42235Jzs;
                                                C37934I1e c37934I1e22 = new C37934I1e();
                                                c37934I1e22.A02 = strA044;
                                                i1eA0022.A04 = c37934I1e22;
                                                i1eA0022.A00 = 5;
                                                jyrA002.A0C = i0dA002.A0Q(ImmutableList.m412of((Object) c40599JKq2, (Object) new C40599JKq(i1eA0022)));
                                                C38652ITt c38652ITt2 = new C38652ITt();
                                                IGB igb2 = new IGB(c38652ITt2, c41681s6A0L, 0, 0);
                                                String[] strArr2 = {"fbUserSession", "headerDescription", "headerTitle"};
                                                igb2.A03 = strArr2;
                                                BitSet bitSetA1D2 = AbstractC93734aB.A1D(3);
                                                igb2.A02 = bitSetA1D2;
                                                igb2.A00 = c38652ITt2;
                                                igb2.A01 = c41681s6A0L;
                                                bitSetA1D2.clear();
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                c38652ITt2.A00 = fbUserSession;
                                                bitSetA1D2.set(0);
                                                c38652ITt2.A02 = strA04;
                                                bitSetA1D2.set(2);
                                                c38652ITt2.A01 = strA042;
                                                AbstractC93744aC.A1G(igb2, bitSetA1D2, strArr2, 1, 3);
                                                jyrA002.A0F = igb2.A00;
                                                jyrA002.A01(callerContext).A02();
                                            }
                                            zeroCmsUtilA125 = AbstractC36435HSq.A12(C41878Jqy.A02);
                                            string4 = activity.getString(2132021757);
                                            str6 = "dismiss_autoflex_data_banner_mobile_center_action_title";
                                        }
                                        strA045 = zeroCmsUtilA125.A04(fbUserSession, str6, string4);
                                        if (!AbstractC57752iI.A00(str, "wifi_banner")) {
                                        }
                                        strA046 = zeroCmsUtilA126.A04(fbUserSession, str7, string5);
                                        JYR jyrA0022 = AbstractC41811Jo4.A00(c41681s6A0L).A00(activity);
                                        I0d i0dA0022 = JCH.A00(c41681s6A0L);
                                        I1E i1eA0032 = JCF.A00(c41681s6A0L);
                                        i1eA0032.A0s(strA045);
                                        AbstractC42040JuP.A0E(SY2.AHy, i1eA0032, JCI.A00(c41681s6A0L));
                                        i1eA0032.A02 = onClickListener;
                                        C37934I1e c37934I1e32 = new C37934I1e();
                                        c37934I1e32.A02 = strA046;
                                        i1eA0032.A04 = c37934I1e32;
                                        i1eA0032.A00 = 5;
                                        C40599JKq c40599JKq22 = new C40599JKq(i1eA0032);
                                        I1E i1eA00222 = JCF.A00(c41681s6A0L);
                                        i1eA00222.A0s(strA043);
                                        AbstractC42040JuP.A0E(SY2.A5m, i1eA00222, JCI.A00(c41681s6A0L));
                                        i1eA00222.A02 = viewOnClickListenerC42235Jzs;
                                        C37934I1e c37934I1e222 = new C37934I1e();
                                        c37934I1e222.A02 = strA044;
                                        i1eA00222.A04 = c37934I1e222;
                                        i1eA00222.A00 = 5;
                                        jyrA0022.A0C = i0dA0022.A0Q(ImmutableList.m412of((Object) c40599JKq22, (Object) new C40599JKq(i1eA00222)));
                                        C38652ITt c38652ITt22 = new C38652ITt();
                                        IGB igb22 = new IGB(c38652ITt22, c41681s6A0L, 0, 0);
                                        String[] strArr22 = {"fbUserSession", "headerDescription", "headerTitle"};
                                        igb22.A03 = strArr22;
                                        BitSet bitSetA1D22 = AbstractC93734aB.A1D(3);
                                        igb22.A02 = bitSetA1D22;
                                        igb22.A00 = c38652ITt22;
                                        igb22.A01 = c41681s6A0L;
                                        bitSetA1D22.clear();
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c38652ITt22.A00 = fbUserSession;
                                        bitSetA1D22.set(0);
                                        c38652ITt22.A02 = strA04;
                                        bitSetA1D22.set(2);
                                        c38652ITt22.A01 = strA042;
                                        AbstractC93744aC.A1G(igb22, bitSetA1D22, strArr22, 1, 3);
                                        jyrA0022.A0F = igb22.A00;
                                        jyrA0022.A01(callerContext).A02();
                                    }
                                    zeroCmsUtilA124 = AbstractC36435HSq.A12(C41878Jqy.A02);
                                    strA0f = C18O.A0f(activity, Long.valueOf(j), 2132021758);
                                    str5 = "dismiss_autoflex_data_banner_snooze_action_body";
                                }
                                strA044 = zeroCmsUtilA124.A04(fbUserSession, str5, strA0f);
                                if (AbstractC57752iI.A00(str, "wifi_banner")) {
                                }
                                strA045 = zeroCmsUtilA125.A04(fbUserSession, str6, string4);
                                if (!AbstractC57752iI.A00(str, "wifi_banner")) {
                                }
                                strA046 = zeroCmsUtilA126.A04(fbUserSession, str7, string5);
                                JYR jyrA00222 = AbstractC41811Jo4.A00(c41681s6A0L).A00(activity);
                                I0d i0dA00222 = JCH.A00(c41681s6A0L);
                                I1E i1eA00322 = JCF.A00(c41681s6A0L);
                                i1eA00322.A0s(strA045);
                                AbstractC42040JuP.A0E(SY2.AHy, i1eA00322, JCI.A00(c41681s6A0L));
                                i1eA00322.A02 = onClickListener;
                                C37934I1e c37934I1e322 = new C37934I1e();
                                c37934I1e322.A02 = strA046;
                                i1eA00322.A04 = c37934I1e322;
                                i1eA00322.A00 = 5;
                                C40599JKq c40599JKq222 = new C40599JKq(i1eA00322);
                                I1E i1eA002222 = JCF.A00(c41681s6A0L);
                                i1eA002222.A0s(strA043);
                                AbstractC42040JuP.A0E(SY2.A5m, i1eA002222, JCI.A00(c41681s6A0L));
                                i1eA002222.A02 = viewOnClickListenerC42235Jzs;
                                C37934I1e c37934I1e2222 = new C37934I1e();
                                c37934I1e2222.A02 = strA044;
                                i1eA002222.A04 = c37934I1e2222;
                                i1eA002222.A00 = 5;
                                jyrA00222.A0C = i0dA00222.A0Q(ImmutableList.m412of((Object) c40599JKq222, (Object) new C40599JKq(i1eA002222)));
                                C38652ITt c38652ITt222 = new C38652ITt();
                                IGB igb222 = new IGB(c38652ITt222, c41681s6A0L, 0, 0);
                                String[] strArr222 = {"fbUserSession", "headerDescription", "headerTitle"};
                                igb222.A03 = strArr222;
                                BitSet bitSetA1D222 = AbstractC93734aB.A1D(3);
                                igb222.A02 = bitSetA1D222;
                                igb222.A00 = c38652ITt222;
                                igb222.A01 = c41681s6A0L;
                                bitSetA1D222.clear();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c38652ITt222.A00 = fbUserSession;
                                bitSetA1D222.set(0);
                                c38652ITt222.A02 = strA04;
                                bitSetA1D222.set(2);
                                c38652ITt222.A01 = strA042;
                                AbstractC93744aC.A1G(igb222, bitSetA1D222, strArr222, 1, 3);
                                jyrA00222.A0F = igb222.A00;
                                jyrA00222.A01(callerContext).A02();
                            }
                            zeroCmsUtilA123 = AbstractC36435HSq.A12(C41878Jqy.A02);
                            string3 = activity.getString(2132021759);
                            str4 = "dismiss_autoflex_data_banner_snooze_action_title";
                        }
                        strA043 = zeroCmsUtilA123.A04(fbUserSession, str4, string3);
                        j = 30;
                        if (!AbstractC57752iI.A00(str, "wifi_banner")) {
                            j = 0;
                        }
                        if (!AbstractC57752iI.A00(str, "wifi_banner")) {
                        }
                        strA044 = zeroCmsUtilA124.A04(fbUserSession, str5, strA0f);
                        if (AbstractC57752iI.A00(str, "wifi_banner")) {
                        }
                        strA045 = zeroCmsUtilA125.A04(fbUserSession, str6, string4);
                        if (!AbstractC57752iI.A00(str, "wifi_banner")) {
                        }
                        strA046 = zeroCmsUtilA126.A04(fbUserSession, str7, string5);
                        JYR jyrA002222 = AbstractC41811Jo4.A00(c41681s6A0L).A00(activity);
                        I0d i0dA002222 = JCH.A00(c41681s6A0L);
                        I1E i1eA003222 = JCF.A00(c41681s6A0L);
                        i1eA003222.A0s(strA045);
                        AbstractC42040JuP.A0E(SY2.AHy, i1eA003222, JCI.A00(c41681s6A0L));
                        i1eA003222.A02 = onClickListener;
                        C37934I1e c37934I1e3222 = new C37934I1e();
                        c37934I1e3222.A02 = strA046;
                        i1eA003222.A04 = c37934I1e3222;
                        i1eA003222.A00 = 5;
                        C40599JKq c40599JKq2222 = new C40599JKq(i1eA003222);
                        I1E i1eA0022222 = JCF.A00(c41681s6A0L);
                        i1eA0022222.A0s(strA043);
                        AbstractC42040JuP.A0E(SY2.A5m, i1eA0022222, JCI.A00(c41681s6A0L));
                        i1eA0022222.A02 = viewOnClickListenerC42235Jzs;
                        C37934I1e c37934I1e22222 = new C37934I1e();
                        c37934I1e22222.A02 = strA044;
                        i1eA0022222.A04 = c37934I1e22222;
                        i1eA0022222.A00 = 5;
                        jyrA002222.A0C = i0dA002222.A0Q(ImmutableList.m412of((Object) c40599JKq2222, (Object) new C40599JKq(i1eA0022222)));
                        C38652ITt c38652ITt2222 = new C38652ITt();
                        IGB igb2222 = new IGB(c38652ITt2222, c41681s6A0L, 0, 0);
                        String[] strArr2222 = {"fbUserSession", "headerDescription", "headerTitle"};
                        igb2222.A03 = strArr2222;
                        BitSet bitSetA1D2222 = AbstractC93734aB.A1D(3);
                        igb2222.A02 = bitSetA1D2222;
                        igb2222.A00 = c38652ITt2222;
                        igb2222.A01 = c41681s6A0L;
                        bitSetA1D2222.clear();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c38652ITt2222.A00 = fbUserSession;
                        bitSetA1D2222.set(0);
                        c38652ITt2222.A02 = strA04;
                        bitSetA1D2222.set(2);
                        c38652ITt2222.A01 = strA042;
                        AbstractC93744aC.A1G(igb2222, bitSetA1D2222, strArr2222, 1, 3);
                        jyrA002222.A0F = igb2222.A00;
                        jyrA002222.A01(callerContext).A02();
                    }
                    zeroCmsUtilA122 = AbstractC36435HSq.A12(C41878Jqy.A02);
                    string2 = activity.getString(2132021754);
                    str3 = "dismiss_autoflex_data_banner_bottom_sheet_body";
                }
                strA042 = zeroCmsUtilA122.A04(fbUserSession, str3, string2);
                if (AbstractC57752iI.A00(str, "wifi_banner")) {
                }
                strA043 = zeroCmsUtilA123.A04(fbUserSession, str4, string3);
                j = 30;
                if (!AbstractC57752iI.A00(str, "wifi_banner")) {
                }
                if (!AbstractC57752iI.A00(str, "wifi_banner")) {
                }
                strA044 = zeroCmsUtilA124.A04(fbUserSession, str5, strA0f);
                if (AbstractC57752iI.A00(str, "wifi_banner")) {
                }
                strA045 = zeroCmsUtilA125.A04(fbUserSession, str6, string4);
                if (!AbstractC57752iI.A00(str, "wifi_banner")) {
                }
                strA046 = zeroCmsUtilA126.A04(fbUserSession, str7, string5);
                JYR jyrA0022222 = AbstractC41811Jo4.A00(c41681s6A0L).A00(activity);
                I0d i0dA0022222 = JCH.A00(c41681s6A0L);
                I1E i1eA0032222 = JCF.A00(c41681s6A0L);
                i1eA0032222.A0s(strA045);
                AbstractC42040JuP.A0E(SY2.AHy, i1eA0032222, JCI.A00(c41681s6A0L));
                i1eA0032222.A02 = onClickListener;
                C37934I1e c37934I1e32222 = new C37934I1e();
                c37934I1e32222.A02 = strA046;
                i1eA0032222.A04 = c37934I1e32222;
                i1eA0032222.A00 = 5;
                C40599JKq c40599JKq22222 = new C40599JKq(i1eA0032222);
                I1E i1eA00222222 = JCF.A00(c41681s6A0L);
                i1eA00222222.A0s(strA043);
                AbstractC42040JuP.A0E(SY2.A5m, i1eA00222222, JCI.A00(c41681s6A0L));
                i1eA00222222.A02 = viewOnClickListenerC42235Jzs;
                C37934I1e c37934I1e222222 = new C37934I1e();
                c37934I1e222222.A02 = strA044;
                i1eA00222222.A04 = c37934I1e222222;
                i1eA00222222.A00 = 5;
                jyrA0022222.A0C = i0dA0022222.A0Q(ImmutableList.m412of((Object) c40599JKq22222, (Object) new C40599JKq(i1eA00222222)));
                C38652ITt c38652ITt22222 = new C38652ITt();
                IGB igb22222 = new IGB(c38652ITt22222, c41681s6A0L, 0, 0);
                String[] strArr22222 = {"fbUserSession", "headerDescription", "headerTitle"};
                igb22222.A03 = strArr22222;
                BitSet bitSetA1D22222 = AbstractC93734aB.A1D(3);
                igb22222.A02 = bitSetA1D22222;
                igb22222.A00 = c38652ITt22222;
                igb22222.A01 = c41681s6A0L;
                bitSetA1D22222.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c38652ITt22222.A00 = fbUserSession;
                bitSetA1D22222.set(0);
                c38652ITt22222.A02 = strA04;
                bitSetA1D22222.set(2);
                c38652ITt22222.A01 = strA042;
                AbstractC93744aC.A1G(igb22222, bitSetA1D22222, strArr22222, 1, 3);
                jyrA0022222.A0F = igb22222.A00;
                jyrA0022222.A01(callerContext).A02();
            }
            zeroCmsUtilA12 = AbstractC36435HSq.A12(C41878Jqy.A02);
            string = activity.getString(2132021755);
            str2 = "dismiss_autoflex_data_banner_bottom_sheet_title";
        }
        strA04 = zeroCmsUtilA12.A04(fbUserSession, str2, string);
        if (!AbstractC57752iI.A00(str, "wifi_banner")) {
        }
        strA042 = zeroCmsUtilA122.A04(fbUserSession, str3, string2);
        if (AbstractC57752iI.A00(str, "wifi_banner")) {
        }
        strA043 = zeroCmsUtilA123.A04(fbUserSession, str4, string3);
        j = 30;
        if (!AbstractC57752iI.A00(str, "wifi_banner")) {
        }
        if (!AbstractC57752iI.A00(str, "wifi_banner")) {
        }
        strA044 = zeroCmsUtilA124.A04(fbUserSession, str5, strA0f);
        if (AbstractC57752iI.A00(str, "wifi_banner")) {
        }
        strA045 = zeroCmsUtilA125.A04(fbUserSession, str6, string4);
        if (!AbstractC57752iI.A00(str, "wifi_banner")) {
        }
        strA046 = zeroCmsUtilA126.A04(fbUserSession, str7, string5);
        JYR jyrA00222222 = AbstractC41811Jo4.A00(c41681s6A0L).A00(activity);
        I0d i0dA00222222 = JCH.A00(c41681s6A0L);
        I1E i1eA00322222 = JCF.A00(c41681s6A0L);
        i1eA00322222.A0s(strA045);
        AbstractC42040JuP.A0E(SY2.AHy, i1eA00322222, JCI.A00(c41681s6A0L));
        i1eA00322222.A02 = onClickListener;
        C37934I1e c37934I1e322222 = new C37934I1e();
        c37934I1e322222.A02 = strA046;
        i1eA00322222.A04 = c37934I1e322222;
        i1eA00322222.A00 = 5;
        C40599JKq c40599JKq222222 = new C40599JKq(i1eA00322222);
        I1E i1eA002222222 = JCF.A00(c41681s6A0L);
        i1eA002222222.A0s(strA043);
        AbstractC42040JuP.A0E(SY2.A5m, i1eA002222222, JCI.A00(c41681s6A0L));
        i1eA002222222.A02 = viewOnClickListenerC42235Jzs;
        C37934I1e c37934I1e2222222 = new C37934I1e();
        c37934I1e2222222.A02 = strA044;
        i1eA002222222.A04 = c37934I1e2222222;
        i1eA002222222.A00 = 5;
        jyrA00222222.A0C = i0dA00222222.A0Q(ImmutableList.m412of((Object) c40599JKq222222, (Object) new C40599JKq(i1eA002222222)));
        C38652ITt c38652ITt222222 = new C38652ITt();
        IGB igb222222 = new IGB(c38652ITt222222, c41681s6A0L, 0, 0);
        String[] strArr222222 = {"fbUserSession", "headerDescription", "headerTitle"};
        igb222222.A03 = strArr222222;
        BitSet bitSetA1D222222 = AbstractC93734aB.A1D(3);
        igb222222.A02 = bitSetA1D222222;
        igb222222.A00 = c38652ITt222222;
        igb222222.A01 = c41681s6A0L;
        bitSetA1D222222.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38652ITt222222.A00 = fbUserSession;
        bitSetA1D222222.set(0);
        c38652ITt222222.A02 = strA04;
        bitSetA1D222222.set(2);
        c38652ITt222222.A01 = strA042;
        AbstractC93744aC.A1G(igb222222, bitSetA1D222222, strArr222222, 1, 3);
        jyrA00222222.A0F = igb222222.A00;
        jyrA00222222.A01(callerContext).A02();
    }
}
