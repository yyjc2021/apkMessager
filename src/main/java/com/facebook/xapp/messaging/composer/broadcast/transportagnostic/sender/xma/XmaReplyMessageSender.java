package com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import p000X.AbstractC187648sH;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.BTP;
import p000X.C0AV;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0C4;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C112725Qa;
import p000X.C112745Qc;
import p000X.C18960nH;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C29675DwU;
import p000X.C2CD;
import p000X.C2F8;
import p000X.C32937FfT;
import p000X.C37781kC;
import p000X.C41739Jmk;
import p000X.C42811uK;
import p000X.C46119Lqo;
import p000X.C82713sZ;
import p000X.ECr;
import p000X.GM2;
import p000X.HIV;
import p000X.HIW;
import p000X.InterfaceC09350Kg;

/* loaded from: classes7.dex */
public final class XmaReplyMessageSender {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final FbUserSession A04;
    public final C0K4 A05;

    public XmaReplyMessageSender(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = context;
        this.A04 = fbUserSession;
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 65700);
        this.A01 = C273318u.A01(context, 101086);
        this.A03 = C273318u.A01(context, 100899);
        C273318u.A01(context, 69377);
        this.A05 = AnonymousClass016.A01(new C29675DwU(this, 37));
        C273318u.A01(context, 99412);
    }

    private final Object A00(String str, InterfaceC09350Kg interfaceC09350Kg) {
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        if (uriA04 == null) {
            return null;
        }
        C2F8 c2f8A01 = C2F8.A01(uriA04);
        C112745Qc c112745Qc = new C112745Qc();
        c112745Qc.A08 = true;
        c112745Qc.A0A = true;
        c2f8A01.A04 = new C82713sZ(c112745Qc);
        C2CD c2cdA04 = c2f8A01.A04();
        C41739Jmk c41739Jmk = (C41739Jmk) C273418w.A0D(this.A01);
        C24750yX.A0F(c2cdA04);
        return c41739Jmk.A01(c2cdA04, interfaceC09350Kg);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x022b A[PHI: r0
      0x022b: PHI (r0v32 java.lang.Integer) = (r0v31 java.lang.Integer), (r0v35 java.lang.Integer) binds: [B:62:0x0228, B:52:0x01bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(C112725Qa c112725Qa, Sticker sticker, SendTamXMAMessageParams sendTamXMAMessageParams, Long l, String str, String str2, String str3, InterfaceC09350Kg interfaceC09350Kg, long j, long j2) {
        HIW hiw;
        String str4;
        C46119Lqo c46119Lqo;
        String strA00;
        String strA002;
        String str5;
        Integer num;
        Integer num2;
        Object objA0F;
        Bitmap bitmap;
        SendTamXMAMessageParams sendTamXMAMessageParams2 = sendTamXMAMessageParams;
        String str6 = str;
        String str7 = str2;
        Number number = l;
        String str8 = str3;
        AbstractC187648sH abstractC187648sH = c112725Qa;
        long j3 = j;
        long j4 = j2;
        XmaReplyMessageSender xmaReplyMessageSender = this;
        if (interfaceC09350Kg instanceof HIW) {
            hiw = (HIW) interfaceC09350Kg;
            int i = hiw.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                hiw.label = i - Integer.MIN_VALUE;
            } else {
                hiw = new HIW(xmaReplyMessageSender, interfaceC09350Kg);
            }
        }
        Object objA00 = hiw.result;
        C0AY c0ay = C0AY.A02;
        int i2 = hiw.label;
        if (i2 == 0) {
            C0AX.A01(objA00);
            str4 = sendTamXMAMessageParams2.A0J;
            if (str4 == null) {
                C18960nH.A0E("XmaReplyMessageSender", "Reply preview uri is null.");
                return null;
            }
            C32937FfT c32937FfT = (C32937FfT) C273418w.A0D(xmaReplyMessageSender.A03);
            FbUserSession fbUserSession = xmaReplyMessageSender.A04;
            hiw.L$0 = xmaReplyMessageSender;
            hiw.L$1 = sendTamXMAMessageParams2;
            hiw.L$2 = str6;
            hiw.L$3 = str7;
            hiw.L$4 = str8;
            hiw.L$5 = number;
            hiw.L$6 = abstractC187648sH;
            hiw.L$7 = str4;
            hiw.J$0 = j3;
            hiw.J$1 = j4;
            hiw.label = 1;
            objA00 = c32937FfT.A00(fbUserSession, sticker, hiw, false);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else if (i2 == 1) {
            j4 = hiw.J$1;
            j3 = hiw.J$0;
            str4 = (String) hiw.L$7;
            abstractC187648sH = (AbstractC187648sH) hiw.L$6;
            number = (Number) hiw.L$5;
            str8 = (String) hiw.L$4;
            str7 = (String) hiw.L$3;
            str6 = (String) hiw.L$2;
            sendTamXMAMessageParams2 = (SendTamXMAMessageParams) hiw.L$1;
            xmaReplyMessageSender = (XmaReplyMessageSender) hiw.L$0;
            C0AX.A01(objA00);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                return objA00;
            }
            j4 = hiw.J$1;
            j3 = hiw.J$0;
            c46119Lqo = (C46119Lqo) hiw.L$7;
            abstractC187648sH = (AbstractC187648sH) hiw.L$6;
            number = (Number) hiw.L$5;
            str8 = (String) hiw.L$4;
            str7 = (String) hiw.L$3;
            str6 = (String) hiw.L$2;
            sendTamXMAMessageParams2 = (SendTamXMAMessageParams) hiw.L$1;
            xmaReplyMessageSender = (XmaReplyMessageSender) hiw.L$0;
            C0AX.A01(objA00);
            BTP btp = (BTP) objA00;
            Bitmap bitmap2 = btp == null ? (Bitmap) btp.A00 : null;
            C0M4 c0m4 = xmaReplyMessageSender.A02.A00;
            C37781kC c37781kC = (C37781kC) c0m4.get();
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            strA00 = GM2.A00(compressFormat, bitmap2, c37781kC, 100);
            if (strA00 == null) {
                strA00 = "";
            }
            Bitmap bitmap3 = (Bitmap) c46119Lqo.A00;
            strA002 = GM2.A00(compressFormat, bitmap3, (C37781kC) c0m4.get(), 100);
            if (strA002 != null) {
                throw AnonymousClass001.A0O();
            }
            hiw.L$0 = xmaReplyMessageSender;
            hiw.L$1 = sendTamXMAMessageParams2;
            hiw.L$2 = str6;
            hiw.L$3 = str7;
            hiw.L$4 = str8;
            hiw.L$5 = number;
            hiw.L$6 = abstractC187648sH;
            hiw.L$7 = c46119Lqo;
            hiw.L$8 = btp;
            hiw.L$9 = strA00;
            hiw.L$10 = strA002;
            hiw.J$0 = j3;
            hiw.J$1 = j4;
            hiw.label = 3;
            String str9 = C42811uK.__redex_internal_original_name;
            C42811uK c42811uK = new C42811uK(1, C0AV.A02(hiw));
            c42811uK.A0G();
            C37781kC c37781kC2 = (C37781kC) c0m4.get();
            int i3 = sendTamXMAMessageParams2.A01;
            int i4 = sendTamXMAMessageParams2.A00;
            String str10 = sendTamXMAMessageParams2.A07;
            String str11 = sendTamXMAMessageParams2.A09;
            Long l2 = sendTamXMAMessageParams2.A05;
            String str12 = sendTamXMAMessageParams2.A0F;
            String str13 = sendTamXMAMessageParams2.A0H;
            String str14 = sendTamXMAMessageParams2.A0I;
            String str15 = sendTamXMAMessageParams2.A0L;
            Integer num3 = sendTamXMAMessageParams2.A03;
            Integer num4 = sendTamXMAMessageParams2.A04;
            if (btp == null || (str5 = btp.A02) == null) {
                str5 = "image/jpeg";
            }
            if (btp == null || (bitmap = (Bitmap) btp.A00) == null) {
                num = null;
                if (btp == null) {
                    num2 = null;
                    c37781kC2.A0F(null, ECr.A00(c42811uK, 124), l2, num3, num4, num, num2, number, str10, str11, str12, str13, str14, str15, strA00, str5, c46119Lqo.A06, c46119Lqo.A04, c46119Lqo.A02.toString(), c46119Lqo.A03, strA002, c46119Lqo.A05, str8, str6, str7, abstractC187648sH == null ? C24750yX.A03(abstractC187648sH.A01) : null, i3, i4, bitmap3.getHeight(), bitmap3.getWidth(), j3, j4);
                    objA0F = c42811uK.A0F();
                    if (objA0F != c0ay) {
                        return objA0F;
                    }
                }
                return c0ay;
            }
            num = new Integer(bitmap.getHeight());
            Bitmap bitmap4 = (Bitmap) btp.A00;
            if (bitmap4 != null) {
                num2 = new Integer(bitmap4.getWidth());
            }
            c37781kC2.A0F(null, ECr.A00(c42811uK, 124), l2, num3, num4, num, num2, number, str10, str11, str12, str13, str14, str15, strA00, str5, c46119Lqo.A06, c46119Lqo.A04, c46119Lqo.A02.toString(), c46119Lqo.A03, strA002, c46119Lqo.A05, str8, str6, str7, abstractC187648sH == null ? C24750yX.A03(abstractC187648sH.A01) : null, i3, i4, bitmap3.getHeight(), bitmap3.getWidth(), j3, j4);
            objA0F = c42811uK.A0F();
            if (objA0F != c0ay) {
                return c0ay;
            }
        }
        C46119Lqo c46119Lqo2 = (C46119Lqo) objA00;
        if (c46119Lqo2 != null) {
            hiw.L$0 = xmaReplyMessageSender;
            hiw.L$1 = sendTamXMAMessageParams2;
            hiw.L$2 = str6;
            hiw.L$3 = str7;
            hiw.L$4 = str8;
            hiw.L$5 = number;
            hiw.L$6 = abstractC187648sH;
            hiw.L$7 = c46119Lqo2;
            hiw.J$0 = j3;
            hiw.J$1 = j4;
            hiw.label = 2;
            Object objA002 = xmaReplyMessageSender.A00(str4, hiw);
            if (objA002 != c0ay) {
                c46119Lqo = c46119Lqo2;
                objA00 = objA002;
                BTP btp2 = (BTP) objA00;
                if (btp2 == null) {
                }
                C0M4 c0m42 = xmaReplyMessageSender.A02.A00;
                C37781kC c37781kC3 = (C37781kC) c0m42.get();
                Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.JPEG;
                strA00 = GM2.A00(compressFormat2, bitmap2, c37781kC3, 100);
                if (strA00 == null) {
                }
                Bitmap bitmap32 = (Bitmap) c46119Lqo.A00;
                strA002 = GM2.A00(compressFormat2, bitmap32, (C37781kC) c0m42.get(), 100);
                if (strA002 != null) {
                }
            }
            return c0ay;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x016d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0173 A[PHI: r2
      0x0173: PHI (r2v5 java.lang.Integer) = (r2v4 java.lang.Integer), (r2v7 java.lang.Integer) binds: [B:46:0x0170, B:38:0x012c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(C112725Qa c112725Qa, SendTamXMAMessageParams sendTamXMAMessageParams, Long l, String str, String str2, String str3, String str4, InterfaceC09350Kg interfaceC09350Kg, long j, long j2) {
        HIV hiv;
        long j3;
        BTP btp;
        C42811uK c42811uK;
        String strA00;
        String str5;
        Integer num;
        Integer num2;
        Bitmap bitmap;
        Bitmap bitmap2;
        SendTamXMAMessageParams sendTamXMAMessageParams2 = sendTamXMAMessageParams;
        String str6 = str;
        String str7 = str2;
        String str8 = str3;
        String str9 = str4;
        Number number = l;
        AbstractC187648sH abstractC187648sH = c112725Qa;
        long j4 = j;
        long j5 = j2;
        XmaReplyMessageSender xmaReplyMessageSender = this;
        if (interfaceC09350Kg instanceof HIV) {
            hiv = (HIV) interfaceC09350Kg;
            if (hiv.f2074$t == 1) {
                int i = hiv.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    hiv.A00 = i - Integer.MIN_VALUE;
                } else {
                    hiv = new HIV(xmaReplyMessageSender, interfaceC09350Kg, 1);
                }
            }
        }
        Object objA00 = hiv.A0C;
        C0AY c0ay = C0AY.A02;
        int i2 = hiv.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            String str10 = sendTamXMAMessageParams2.A0J;
            if (str10 == null) {
                C18960nH.A0E("XmaReplyMessageSender", "Reply preview uri is null.");
            } else {
                hiv.A03 = xmaReplyMessageSender;
                hiv.A04 = sendTamXMAMessageParams2;
                hiv.A05 = str6;
                hiv.A06 = str7;
                hiv.A07 = str8;
                hiv.A08 = str9;
                hiv.A09 = number;
                hiv.A0A = abstractC187648sH;
                hiv.A01 = j4;
                j3 = j5;
                hiv.A02 = j3;
                hiv.A00 = 1;
                objA00 = xmaReplyMessageSender.A00(str10, hiv);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                btp = (BTP) objA00;
                hiv.A03 = xmaReplyMessageSender;
                hiv.A04 = sendTamXMAMessageParams2;
                hiv.A05 = str6;
                hiv.A06 = str7;
                hiv.A07 = str8;
                hiv.A08 = str9;
                hiv.A09 = number;
                hiv.A0A = abstractC187648sH;
                hiv.A0B = btp;
                hiv.A01 = j4;
                hiv.A02 = j3;
                hiv.A00 = 2;
                String str11 = C42811uK.__redex_internal_original_name;
                c42811uK = new C42811uK(1, C0AV.A02(hiv));
                c42811uK.A0G();
                C0M4 c0m4 = xmaReplyMessageSender.A02.A00;
                C37781kC c37781kC = (C37781kC) c0m4.get();
                int i3 = sendTamXMAMessageParams2.A01;
                int i4 = sendTamXMAMessageParams2.A00;
                String str12 = sendTamXMAMessageParams2.A07;
                String str13 = sendTamXMAMessageParams2.A09;
                Long l2 = sendTamXMAMessageParams2.A05;
                String str14 = sendTamXMAMessageParams2.A0F;
                String str15 = sendTamXMAMessageParams2.A0H;
                String str16 = sendTamXMAMessageParams2.A0I;
                String str17 = sendTamXMAMessageParams2.A0L;
                Integer num3 = sendTamXMAMessageParams2.A03;
                Integer num4 = sendTamXMAMessageParams2.A04;
                strA00 = GM2.A00(Bitmap.CompressFormat.JPEG, btp == null ? (Bitmap) btp.A00 : null, (C37781kC) c0m4.get(), 100);
                if (strA00 == null) {
                }
                if (btp != null) {
                    str5 = "image/jpeg";
                    if (btp != null) {
                        num = null;
                        if (btp == null) {
                            bitmap = (Bitmap) btp.A00;
                            if (bitmap == null) {
                            }
                            c37781kC.A0L(ECr.A00(c42811uK, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS), l2, num3, num4, num, num2, number, str6, str12, str13, str14, str15, str16, str17, strA00, str5, str9, str7, str8, abstractC187648sH != null ? C24750yX.A03(abstractC187648sH.A01) : null, i3, i4, j4, j5);
                            if (c42811uK.A0F() == c0ay) {
                            }
                        }
                    }
                }
            }
        } else if (i2 == 1) {
            j3 = hiv.A02;
            j5 = j3;
            j4 = hiv.A01;
            abstractC187648sH = (AbstractC187648sH) hiv.A0A;
            number = (Number) hiv.A09;
            str9 = (String) hiv.A08;
            str8 = (String) hiv.A07;
            str7 = (String) hiv.A06;
            str6 = (String) hiv.A05;
            sendTamXMAMessageParams2 = (SendTamXMAMessageParams) hiv.A04;
            xmaReplyMessageSender = (XmaReplyMessageSender) hiv.A03;
            C0AX.A01(objA00);
            btp = (BTP) objA00;
            hiv.A03 = xmaReplyMessageSender;
            hiv.A04 = sendTamXMAMessageParams2;
            hiv.A05 = str6;
            hiv.A06 = str7;
            hiv.A07 = str8;
            hiv.A08 = str9;
            hiv.A09 = number;
            hiv.A0A = abstractC187648sH;
            hiv.A0B = btp;
            hiv.A01 = j4;
            hiv.A02 = j3;
            hiv.A00 = 2;
            String str112 = C42811uK.__redex_internal_original_name;
            c42811uK = new C42811uK(1, C0AV.A02(hiv));
            c42811uK.A0G();
            C0M4 c0m42 = xmaReplyMessageSender.A02.A00;
            C37781kC c37781kC2 = (C37781kC) c0m42.get();
            int i32 = sendTamXMAMessageParams2.A01;
            int i42 = sendTamXMAMessageParams2.A00;
            String str122 = sendTamXMAMessageParams2.A07;
            String str132 = sendTamXMAMessageParams2.A09;
            Long l22 = sendTamXMAMessageParams2.A05;
            String str142 = sendTamXMAMessageParams2.A0F;
            String str152 = sendTamXMAMessageParams2.A0H;
            String str162 = sendTamXMAMessageParams2.A0I;
            String str172 = sendTamXMAMessageParams2.A0L;
            Integer num32 = sendTamXMAMessageParams2.A03;
            Integer num42 = sendTamXMAMessageParams2.A04;
            strA00 = GM2.A00(Bitmap.CompressFormat.JPEG, btp == null ? (Bitmap) btp.A00 : null, (C37781kC) c0m42.get(), 100);
            if (strA00 == null) {
                strA00 = "";
            }
            if (btp != null || (str5 = btp.A02) == null) {
                str5 = "image/jpeg";
            }
            if (btp != null || (bitmap2 = (Bitmap) btp.A00) == null) {
                num = null;
                if (btp == null) {
                    num2 = null;
                    c37781kC2.A0L(ECr.A00(c42811uK, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS), l22, num32, num42, num, num2, number, str6, str122, str132, str142, str152, str162, str172, strA00, str5, str9, str7, str8, abstractC187648sH != null ? C24750yX.A03(abstractC187648sH.A01) : null, i32, i42, j4, j5);
                    if (c42811uK.A0F() == c0ay) {
                        return c0ay;
                    }
                }
            } else {
                num = new Integer(bitmap2.getHeight());
            }
            bitmap = (Bitmap) btp.A00;
            if (bitmap == null) {
                num2 = new Integer(bitmap.getWidth());
            }
            c37781kC2.A0L(ECr.A00(c42811uK, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS), l22, num32, num42, num, num2, number, str6, str122, str132, str142, str152, str162, str172, strA00, str5, str9, str7, str8, abstractC187648sH != null ? C24750yX.A03(abstractC187648sH.A01) : null, i32, i42, j4, j5);
            if (c42811uK.A0F() == c0ay) {
            }
        } else {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        return C0Es.A00;
    }
}
