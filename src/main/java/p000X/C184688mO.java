package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.8mO */
/* loaded from: classes5.dex */
public final class C184688mO {
    public final Context A00;
    public final C1Ae A01;
    public final C273418w A02;
    public final C273418w A03;

    public C184688mO(C1Ae c1Ae) {
        this.A01 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        Context context = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        this.A00 = context;
        this.A03 = C27791Ba.A00(context, 68519);
        this.A02 = C273318u.A03(interfaceC76673fl, 49184);
    }

    public final String A00(FbUserSession fbUserSession, Message message, ThreadCustomization threadCustomization) {
        String strA0t = AbstractC165617oR.A0t(this.A00.getResources(), ((C2VJ) C273418w.A0D(this.A03)).A04(C2A7.A00(message)), A01(fbUserSession, message, threadCustomization, true), 2132027065);
        C24750yX.A0C(strA0t);
        return strA0t;
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A01(FbUserSession fbUserSession, Message message, ThreadCustomization threadCustomization, boolean z) throws Resources.NotFoundException {
        String strA0D;
        SecretString secretString;
        String strA05;
        Resources resources;
        int i;
        Resources resources2;
        int i2;
        Object[] objArr;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(message, 1);
        InterfaceC76673fl interfaceC76673fl = this.A01.A00.A00;
        boolean zA00 = ((C181278g2) C1C7.A03(interfaceC76673fl, fbUserSession, 66539)).A00(message);
        if (zA00) {
            strA0D = null;
        } else {
            ParticipantInfo participantInfo = message.A0L;
            String str = (participantInfo == null || (secretString = participantInfo.A0A) == null) ? null : secretString.A00;
            if (threadCustomization == null || z) {
                strA0D = str;
            } else {
                strA0D = ((C2NJ) C1C7.A03(interfaceC76673fl, fbUserSession, 16774)).A0D(participantInfo, threadCustomization);
                if (strA0D == null || strA0D.length() == 0) {
                    ThreadKey threadKey = message.A0V;
                    if ((threadKey != null ? threadKey.A06 : null) != C2M9.A0M || participantInfo == null || (strA0D = ((C2NK) C1C7.A03(interfaceC76673fl, fbUserSession, 16775)).A01(participantInfo)) == null || strA0D.length() == 0) {
                    }
                }
            }
        }
        String str2 = message.A0F().A00;
        if (str2 == null || str2.length() == 0) {
            String str3 = message.A1w;
            if (str3 == null || str3.length() == 0) {
                strA05 = ((C101044nh) this.A02.A00.get()).A05(message, threadCustomization);
                if (strA05 == null || strA05.length() == 0) {
                    if (zA00) {
                        resources = this.A00.getResources();
                        i = 2132034953;
                    } else if (strA0D == null || strA0D.length() == 0) {
                        resources = this.A00.getResources();
                        i = 2132034955;
                    } else {
                        resources2 = this.A00.getResources();
                        i2 = 2132034954;
                        objArr = new Object[]{strA0D};
                    }
                    strA05 = resources.getString(i);
                    C24750yX.A0C(strA05);
                }
            } else {
                if (C5x9.A03(str3)) {
                    C273318u.A06(interfaceC76673fl, 68308);
                    String strA17 = AbstractC93734aB.A17(str3, C1923494u.A00);
                    if (strA17 != null) {
                        str3 = strA17;
                    }
                }
                Sticker stickerA02 = ((C139266fc) C1C7.A03(interfaceC76673fl, fbUserSession, 66663)).A02(str3);
                if (stickerA02 == null || (str2 = stickerA02.A0E) == null || str2.length() == 0) {
                    if (zA00) {
                        resources = this.A00.getResources();
                        i = 2132033462;
                    } else if (strA0D == null || strA0D.length() == 0) {
                        resources = this.A00.getResources();
                        i = 2132033464;
                    } else {
                        resources2 = this.A00.getResources();
                        i2 = 2132033463;
                        objArr = new Object[]{strA0D};
                    }
                    strA05 = resources.getString(i);
                    C24750yX.A0C(strA05);
                } else {
                    if (zA00) {
                        resources2 = this.A00.getResources();
                        i2 = 2132033461;
                    } else if (strA0D == null || strA0D.length() == 0) {
                        resources2 = this.A00.getResources();
                        i2 = 2132033466;
                    } else {
                        resources2 = this.A00.getResources();
                        i2 = 2132033465;
                        objArr = new Object[]{strA0D, str2};
                    }
                    objArr = new Object[]{str2};
                }
            }
            return strA05;
        }
        if (zA00) {
            resources2 = this.A00.getResources();
            i2 = 2132033986;
            objArr = new Object[]{str2};
        } else {
            if (strA0D == null || strA0D.length() == 0) {
                return str2;
            }
            resources2 = this.A00.getResources();
            i2 = 2132033987;
            objArr = new Object[]{strA0D, str2};
        }
        strA05 = resources2.getString(i2, objArr);
        C24750yX.A0C(strA05);
        return strA05;
    }
}
