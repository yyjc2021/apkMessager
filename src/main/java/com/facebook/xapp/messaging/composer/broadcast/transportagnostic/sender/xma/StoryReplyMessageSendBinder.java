package com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.inject.FbInjector;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONException;
import p000X.AbstractC12100Xa;
import p000X.AbstractC141356jR;
import p000X.AbstractC16250gj;
import p000X.AbstractC165617oR;
import p000X.AbstractC18180ln;
import p000X.AbstractC22364AkP;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.BTP;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0C4;
import p000X.C0Es;
import p000X.C113765Vi;
import p000X.C141366jS;
import p000X.C157607aJ;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C1Ae;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C2CD;
import p000X.C32937FfT;
import p000X.C37781kC;
import p000X.C41739Jmk;
import p000X.C46119Lqo;
import p000X.C5QY;
import p000X.C5QZ;
import p000X.C7VH;
import p000X.EEM;
import p000X.EES;
import p000X.EZR;
import p000X.EnumC143496nE;
import p000X.FNB;
import p000X.GM2;
import p000X.HIV;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC113135Si;
import p000X.InterfaceC76673fl;

/* loaded from: classes7.dex */
public final class StoryReplyMessageSendBinder {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    /* JADX WARN: Removed duplicated region for block: B:114:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(FbUserSession fbUserSession, Sticker sticker, SendTamXMAMessageParams sendTamXMAMessageParams, String str, String str2, String str3, InterfaceC09350Kg interfaceC09350Kg, long j, long j2) {
        boolean z;
        HIV hiv;
        C2CD c2cdA0J;
        MailboxCallback mailboxCallback;
        StoryReplyMessageSendBinder storyReplyMessageSendBinder;
        String str4;
        C46119Lqo c46119Lqo;
        String strA00;
        String strA002;
        String strA03;
        String str5;
        Integer num;
        Bitmap bitmap;
        Bitmap bitmap2;
        SendTamXMAMessageParams sendTamXMAMessageParams2 = sendTamXMAMessageParams;
        Sticker sticker2 = sticker;
        String str6 = str;
        String str7 = str2;
        FbUserSession fbUserSession2 = fbUserSession;
        String str8 = str3;
        long j3 = j;
        long j4 = j2;
        if (interfaceC09350Kg instanceof HIV) {
            z = ((HIV) interfaceC09350Kg).f2074$t == 0;
        }
        if (z) {
            hiv = (HIV) interfaceC09350Kg;
            int i = hiv.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                hiv.A00 = i - Integer.MIN_VALUE;
            } else {
                hiv = new HIV(this, interfaceC09350Kg, 0);
            }
        }
        Object objA00 = hiv.A0C;
        C0AY c0ay = C0AY.A02;
        int i2 = hiv.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            String str9 = sendTamXMAMessageParams2.A0J;
            if (str9 == null) {
                str4 = " story preview uri is null.";
            } else {
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(str9);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 == null) {
                    str4 = " story preview uri is invalid.";
                } else {
                    c2cdA0J = AbstractC22364AkP.A0J(uriA04);
                    C32937FfT c32937FfT = (C32937FfT) C273418w.A0D(this.A02);
                    hiv.A03 = this;
                    hiv.A04 = sendTamXMAMessageParams2;
                    hiv.A05 = sticker2;
                    hiv.A06 = str6;
                    hiv.A07 = str7;
                    mailboxCallback = null;
                    hiv.A08 = null;
                    hiv.A09 = fbUserSession2;
                    hiv.A0A = str8;
                    hiv.A0B = c2cdA0J;
                    hiv.A01 = j3;
                    hiv.A02 = j4;
                    hiv.A00 = 1;
                    objA00 = c32937FfT.A00(fbUserSession2, sticker2, hiv, false);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    storyReplyMessageSendBinder = this;
                }
            }
            C18960nH.A0E("StoryReplyMessageSendBinder", str4);
            return C0Es.A00;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            j4 = hiv.A02;
            j3 = hiv.A01;
            c46119Lqo = (C46119Lqo) hiv.A0B;
            str8 = (String) hiv.A0A;
            fbUserSession2 = (FbUserSession) hiv.A09;
            mailboxCallback = (MailboxCallback) hiv.A08;
            str7 = (String) hiv.A07;
            str6 = (String) hiv.A06;
            sticker2 = (Sticker) hiv.A05;
            sendTamXMAMessageParams2 = (SendTamXMAMessageParams) hiv.A04;
            storyReplyMessageSendBinder = (StoryReplyMessageSendBinder) hiv.A03;
            C0AX.A01(objA00);
            BTP btp = (BTP) objA00;
            C37781kC c37781kC = (C37781kC) AbstractC165617oR.A0m(storyReplyMessageSendBinder.A00, fbUserSession2, 65700);
            Bitmap bitmap3 = btp == null ? (Bitmap) btp.A00 : null;
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            strA00 = GM2.A00(compressFormat, bitmap3, c37781kC, 100);
            if (strA00 == null) {
                strA00 = "";
            }
            Bitmap bitmap4 = (Bitmap) c46119Lqo.A00;
            strA002 = GM2.A00(compressFormat, bitmap4, c37781kC, 100);
            if (strA002 != null) {
                throw AnonymousClass001.A0O();
            }
            AbstractC165617oR.A19(storyReplyMessageSendBinder.A03, sticker2, 0);
            EnumC143496nE enumC143496nE = sticker2.A0A;
            EnumC143496nE enumC143496nE2 = EnumC143496nE.AVATAR;
            if (C18O.A1W(enumC143496nE, enumC143496nE2) && C18N.A1X(C1CO.A08(), 36317483247809111L)) {
                ArrayList arrayListA1E = AbstractC16250gj.A1E(FNB.A03, FNB.A0d);
                FbInjector.A00();
                Integer numA00 = C7VH.A00(fbUserSession2);
                if (numA00 != null) {
                    int iIntValue = numA00.intValue();
                    if (iIntValue == 0) {
                        arrayListA1E.add(FNB.A04);
                    } else if (iIntValue == 1) {
                        arrayListA1E.add(FNB.A05);
                    }
                }
                strA03 = C24750yX.A03(EEM.A00(new C5QZ(), new C5QY(), ImmutableList.copyOf((Collection) AbstractC12100Xa.A0i(arrayListA1E))).A01);
            } else {
                strA03 = null;
            }
            int i3 = sendTamXMAMessageParams2.A01;
            int i4 = sendTamXMAMessageParams2.A00;
            String str10 = sendTamXMAMessageParams2.A07;
            String str11 = sendTamXMAMessageParams2.A09;
            Number number = sendTamXMAMessageParams2.A05;
            String str12 = sendTamXMAMessageParams2.A0F;
            String str13 = sendTamXMAMessageParams2.A0H;
            String str14 = sendTamXMAMessageParams2.A0I;
            String str15 = sendTamXMAMessageParams2.A0L;
            Number number2 = sendTamXMAMessageParams2.A03;
            Number number3 = sendTamXMAMessageParams2.A04;
            if (btp == null || (str5 = btp.A02) == null) {
                str5 = "image/jpeg";
            }
            Number num2 = (btp == null || (bitmap2 = (Bitmap) btp.A00) == null) ? null : new Integer(bitmap2.getHeight());
            Number num3 = (btp == null || (bitmap = (Bitmap) btp.A00) == null) ? null : new Integer(bitmap.getWidth());
            String str16 = c46119Lqo.A06;
            String str17 = c46119Lqo.A04;
            String string = c46119Lqo.A02.toString();
            String str18 = c46119Lqo.A03;
            String str19 = c46119Lqo.A05;
            int height = bitmap4.getHeight();
            int width = bitmap4.getWidth();
            InterfaceC76673fl interfaceC76673fl = storyReplyMessageSendBinder.A00.A00.A00;
            C273418w c273418wA03 = C273318u.A03(interfaceC76673fl, 68513);
            C273418w.A0G(storyReplyMessageSendBinder.A03);
            boolean zA1W = C18O.A1W(enumC143496nE, enumC143496nE2);
            InterfaceC113135Si c113765Vi = null;
            strA00 = null;
            String strA003 = null;
            c113765Vi = null;
            if (zA1W) {
                C273418w.A0G(c273418wA03);
                if (C157607aJ.A00(fbUserSession2)) {
                    AvatarConfigRepository avatarConfigRepository = (AvatarConfigRepository) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession2, 67685);
                    EZR ezr = new EZR();
                    String str20 = sticker2.A0F;
                    C24750yX.A0G(str20, 0);
                    try {
                        AbstractC93734aB.A1O(ezr, str20, AbstractC93724aA.A00(102));
                    } catch (JSONException unused2) {
                    }
                    C141366jS c141366jS = avatarConfigRepository.A00;
                    if (c141366jS != null && (num = c141366jS.A03) != null) {
                        strA003 = AbstractC141356jR.A00(num);
                    }
                    ezr.A08("avatar_style", strA003);
                    EES ees = new EES();
                    try {
                        AbstractC93734aB.A1O(ees, ezr.A00, "sticker");
                    } catch (JSONException unused3) {
                    }
                    c113765Vi = new C113765Vi(ees.A00);
                }
            }
            c37781kC.A0F(c113765Vi, mailboxCallback, number, number2, number3, num2, num3, str8 != null ? AbstractC18180ln.A0g(str8) : null, str10, str11, str12, str13, str14, str15, strA00, str5, str16, str17, string, str18, strA002, str19, null, str6, str7, strA03, i3, i4, height, width, j3, j4);
            return C0Es.A00;
        }
        j4 = hiv.A02;
        j3 = hiv.A01;
        c2cdA0J = (C2CD) hiv.A0B;
        str8 = (String) hiv.A0A;
        fbUserSession2 = (FbUserSession) hiv.A09;
        mailboxCallback = (MailboxCallback) hiv.A08;
        str7 = (String) hiv.A07;
        str6 = (String) hiv.A06;
        sticker2 = (Sticker) hiv.A05;
        sendTamXMAMessageParams2 = (SendTamXMAMessageParams) hiv.A04;
        storyReplyMessageSendBinder = (StoryReplyMessageSendBinder) hiv.A03;
        C0AX.A01(objA00);
        c46119Lqo = (C46119Lqo) objA00;
        if (c46119Lqo != null) {
            C41739Jmk c41739Jmk = (C41739Jmk) C273418w.A0D(storyReplyMessageSendBinder.A01);
            C24750yX.A0F(c2cdA0J);
            hiv.A03 = storyReplyMessageSendBinder;
            hiv.A04 = sendTamXMAMessageParams2;
            hiv.A05 = sticker2;
            hiv.A06 = str6;
            hiv.A07 = str7;
            hiv.A08 = mailboxCallback;
            hiv.A09 = fbUserSession2;
            hiv.A0A = str8;
            hiv.A0B = c46119Lqo;
            hiv.A01 = j3;
            hiv.A02 = j4;
            hiv.A00 = 2;
            objA00 = c41739Jmk.A01(c2cdA0J, hiv);
            if (objA00 == c0ay) {
                return c0ay;
            }
            BTP btp2 = (BTP) objA00;
            C37781kC c37781kC2 = (C37781kC) AbstractC165617oR.A0m(storyReplyMessageSendBinder.A00, fbUserSession2, 65700);
            if (btp2 == null) {
            }
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.JPEG;
            strA00 = GM2.A00(compressFormat2, bitmap3, c37781kC2, 100);
            if (strA00 == null) {
            }
            Bitmap bitmap42 = (Bitmap) c46119Lqo.A00;
            strA002 = GM2.A00(compressFormat2, bitmap42, c37781kC2, 100);
            if (strA002 != null) {
            }
        }
        return C0Es.A00;
    }
}
