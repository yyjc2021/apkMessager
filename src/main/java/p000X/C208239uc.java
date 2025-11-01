package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.callinfo.gen.UserProfile;
import com.facebook.user.model.Name;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Collection;

/* renamed from: X.9uc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C208239uc {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C5TM A05;
    public CallParticipant A06;
    public C40531pn A07;
    public ImmutableMap A08;
    public Integer A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;

    /* JADX WARN: Failed to find 'out' block for switch in B:33:0x0080. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x027a A[PHI: r2
      0x027a: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v73 java.lang.String) binds: [B:159:0x0276, B:24:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(C208239uc c208239uc, Integer num) {
        String str;
        String str2;
        String str3;
        String strA02;
        String string;
        Context context;
        int i;
        Object[] objArr;
        Context context2;
        int i2;
        String string2;
        UserProfile userProfile;
        UserProfile userProfile2;
        C24750yX.A0G(num, 0);
        Integer num2 = c208239uc.A09;
        if (num2 == null) {
            str = "warningType";
        } else {
            boolean zA1W = C18O.A1W(num2, C0RG.A01);
            ImmutableMap immutableMap = c208239uc.A08;
            str = "eligibleParticipants";
            if (immutableMap != null) {
                if (immutableMap.isEmpty()) {
                    return C18N.A0t(c208239uc.A00, zA1W ? 2132032270 : 2132032023);
                }
                ImmutableMap immutableMap2 = c208239uc.A08;
                if (immutableMap2 != null) {
                    Collection collectionValues = immutableMap2.values();
                    C24750yX.A0C(collectionValues);
                    Name name = ((Name[]) collectionValues.toArray(new Name[0]))[0];
                    C24750yX.A0K(name, "null cannot be cast to non-null type com.facebook.user.model.Name");
                    String strA00 = name.A00();
                    String strA03 = name.A03();
                    CallParticipant callParticipant = c208239uc.A06;
                    if (callParticipant == null || (userProfile2 = callParticipant.userProfile) == null) {
                        str2 = null;
                        if (callParticipant == null) {
                            str3 = null;
                        }
                        strA02 = new Name(str2, str3, null).A02();
                        if (callParticipant != null || (userProfile = callParticipant.userProfile) == null || (string = userProfile.firstName) == null) {
                            Context context3 = c208239uc.A00;
                            strA02 = context3.getString(2132032043);
                            string = context3.getString(2132032043);
                        }
                        switch (num.intValue()) {
                            case 0:
                                context2 = c208239uc.A00;
                                i2 = 2132032017;
                                if (zA1W) {
                                    i2 = 2132032306;
                                }
                                string2 = context2.getString(i2);
                                break;
                            case 1:
                                context2 = c208239uc.A00;
                                i2 = 2132032012;
                                if (zA1W) {
                                    i2 = 2132032301;
                                }
                                string2 = context2.getString(i2);
                                break;
                            case 2:
                                context2 = c208239uc.A00;
                                i2 = 2132032009;
                                if (zA1W) {
                                    i2 = 2132032298;
                                }
                                string2 = context2.getString(i2);
                                break;
                            case 3:
                                context = c208239uc.A00;
                                i = 2132032011;
                                if (zA1W) {
                                    i = 2132032300;
                                }
                                objArr = new Object[]{c208239uc.A0B};
                                string2 = context.getString(i, objArr);
                                break;
                            case 4:
                                context = c208239uc.A00;
                                i = 2132032010;
                                if (zA1W) {
                                    i = 2132032299;
                                }
                                objArr = new Object[]{c208239uc.A0B};
                                string2 = context.getString(i, objArr);
                                break;
                            case 5:
                                context = c208239uc.A00;
                                i = 2132032018;
                                if (zA1W) {
                                    i = 2132032307;
                                }
                                objArr = new Object[]{strA03};
                                string2 = context.getString(i, objArr);
                                break;
                            case 6:
                                context = c208239uc.A00;
                                i = 2132032016;
                                if (zA1W) {
                                    i = 2132032305;
                                }
                                objArr = new Object[]{strA00, strA03};
                                string2 = context.getString(i, objArr);
                                break;
                            case 7:
                                context = c208239uc.A00;
                                i = 2132032013;
                                if (zA1W) {
                                    i = 2132032302;
                                }
                                objArr = new Object[]{strA00, strA03};
                                string2 = context.getString(i, objArr);
                                break;
                            case 8:
                                context = c208239uc.A00;
                                i = 2132032015;
                                if (zA1W) {
                                    i = 2132032304;
                                }
                                objArr = new Object[3];
                                objArr[0] = strA00;
                                objArr[1] = strA03;
                                objArr[2] = c208239uc.A0B;
                                string2 = context.getString(i, objArr);
                                break;
                            case 9:
                                context = c208239uc.A00;
                                i = 2132032014;
                                if (zA1W) {
                                    i = 2132032303;
                                }
                                objArr = new Object[3];
                                objArr[0] = strA00;
                                objArr[1] = strA03;
                                objArr[2] = c208239uc.A0B;
                                string2 = context.getString(i, objArr);
                                break;
                            case 10:
                                context2 = c208239uc.A00;
                                i2 = 2132032026;
                                if (zA1W) {
                                    i2 = 2132032273;
                                }
                                string2 = context2.getString(i2);
                                break;
                            case 11:
                                context2 = c208239uc.A00;
                                i2 = 2132032025;
                                if (zA1W) {
                                    i2 = 2132032272;
                                }
                                string2 = context2.getString(i2);
                                break;
                            case 12:
                                context = c208239uc.A00;
                                i = 2132032028;
                                if (zA1W) {
                                    i = 2132032275;
                                }
                                objArr = new Object[]{strA00, strA03};
                                string2 = context.getString(i, objArr);
                                break;
                            case 13:
                                context = c208239uc.A00;
                                i = 2132032027;
                                if (zA1W) {
                                    i = 2132032274;
                                }
                                objArr = new Object[]{strA00, strA03};
                                string2 = context.getString(i, objArr);
                                break;
                            case 14:
                                context = c208239uc.A00;
                                i = 2132032007;
                                if (zA1W) {
                                    i = 2132032296;
                                }
                                objArr = new Object[]{strA03};
                                string2 = context.getString(i, objArr);
                                break;
                            case 15:
                                context = c208239uc.A00;
                                i = 2132032002;
                                if (zA1W) {
                                    i = 2132032291;
                                }
                                objArr = new Object[]{strA02, string};
                                string2 = context.getString(i, objArr);
                                break;
                            case 16:
                                context = c208239uc.A00;
                                i = 2132031999;
                                if (zA1W) {
                                    i = 2132032288;
                                }
                                objArr = new Object[]{strA02, string};
                                string2 = context.getString(i, objArr);
                                break;
                            case 17:
                                context = c208239uc.A00;
                                i = 2132032001;
                                if (zA1W) {
                                    i = 2132032290;
                                }
                                objArr = new Object[3];
                                objArr[0] = strA02;
                                objArr[1] = string;
                                objArr[2] = c208239uc.A0B;
                                string2 = context.getString(i, objArr);
                                break;
                            case 18:
                                context = c208239uc.A00;
                                i = 2132032000;
                                if (zA1W) {
                                    i = 2132032289;
                                }
                                objArr = new Object[3];
                                objArr[0] = strA02;
                                objArr[1] = string;
                                objArr[2] = c208239uc.A0B;
                                string2 = context.getString(i, objArr);
                                break;
                            case 19:
                                context = c208239uc.A00;
                                i = 2132032008;
                                if (zA1W) {
                                    i = 2132032297;
                                }
                                objArr = new Object[]{strA03};
                                string2 = context.getString(i, objArr);
                                break;
                            case 20:
                                context = c208239uc.A00;
                                i = 2132032006;
                                if (zA1W) {
                                    i = 2132032295;
                                }
                                objArr = new Object[]{strA00, strA03};
                                string2 = context.getString(i, objArr);
                                break;
                            case 21:
                                context = c208239uc.A00;
                                i = 2132032003;
                                if (zA1W) {
                                    i = 2132032292;
                                }
                                objArr = new Object[]{strA00, strA03};
                                string2 = context.getString(i, objArr);
                                break;
                            case 22:
                                context = c208239uc.A00;
                                i = 2132032005;
                                if (zA1W) {
                                    i = 2132032294;
                                }
                                objArr = new Object[3];
                                objArr[0] = strA00;
                                objArr[1] = strA03;
                                objArr[2] = c208239uc.A0B;
                                string2 = context.getString(i, objArr);
                                break;
                            case 23:
                                context = c208239uc.A00;
                                i = 2132032004;
                                if (zA1W) {
                                    i = 2132032293;
                                }
                                objArr = new Object[3];
                                objArr[0] = strA00;
                                objArr[1] = strA03;
                                objArr[2] = c208239uc.A0B;
                                string2 = context.getString(i, objArr);
                                break;
                            case 24:
                                context = c208239uc.A00;
                                i = 2132032040;
                                if (zA1W) {
                                    i = 2132032287;
                                }
                                objArr = new Object[]{strA03};
                                string2 = context.getString(i, objArr);
                                break;
                            case 25:
                                context = c208239uc.A00;
                                i = 2132032039;
                                if (zA1W) {
                                    i = 2132032286;
                                }
                                objArr = new Object[]{strA03};
                                string2 = context.getString(i, objArr);
                                break;
                            case 26:
                                context2 = c208239uc.A00;
                                i2 = 2132032038;
                                if (zA1W) {
                                    i2 = 2132032285;
                                }
                                string2 = context2.getString(i2);
                                break;
                            case 27:
                                context2 = c208239uc.A00;
                                i2 = 2132032037;
                                if (zA1W) {
                                    i2 = 2132032284;
                                }
                                string2 = context2.getString(i2);
                                break;
                            case 28:
                                context = c208239uc.A00;
                                i = 2132032036;
                                if (zA1W) {
                                    i = 2132032283;
                                }
                                objArr = new Object[]{strA02, strA00, strA03};
                                string2 = context.getString(i, objArr);
                                break;
                            case 29:
                                context = c208239uc.A00;
                                i = 2132032033;
                                if (zA1W) {
                                    i = 2132032280;
                                }
                                objArr = new Object[]{strA02, strA00, strA03};
                                string2 = context.getString(i, objArr);
                                break;
                            case 30:
                                context = c208239uc.A00;
                                i = 2132032035;
                                if (zA1W) {
                                    i = 2132032282;
                                }
                                objArr = new Object[]{strA02, c208239uc.A0B, strA00, strA03};
                                string2 = context.getString(i, objArr);
                                break;
                            case 31:
                                context = c208239uc.A00;
                                i = 2132032034;
                                if (zA1W) {
                                    i = 2132032281;
                                }
                                objArr = new Object[]{strA02, c208239uc.A0B, strA00, strA03};
                                string2 = context.getString(i, objArr);
                                break;
                            case 32:
                                context = c208239uc.A00;
                                i = 2132032032;
                                if (zA1W) {
                                    i = 2132032279;
                                }
                                objArr = new Object[]{strA02};
                                string2 = context.getString(i, objArr);
                                break;
                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                context = c208239uc.A00;
                                i = 2132032029;
                                if (zA1W) {
                                    i = 2132032276;
                                }
                                objArr = new Object[]{strA02};
                                string2 = context.getString(i, objArr);
                                break;
                            case 34:
                                context = c208239uc.A00;
                                i = 2132032031;
                                if (zA1W) {
                                    i = 2132032278;
                                }
                                objArr = new Object[]{strA02, c208239uc.A0B};
                                string2 = context.getString(i, objArr);
                                break;
                            default:
                                context = c208239uc.A00;
                                i = 2132032030;
                                if (zA1W) {
                                    i = 2132032277;
                                }
                                objArr = new Object[]{strA02, c208239uc.A0B};
                                string2 = context.getString(i, objArr);
                                break;
                        }
                        C24750yX.A0F(string2);
                        return string2;
                    }
                    str2 = userProfile2.firstName;
                    UserProfile userProfile3 = callParticipant.userProfile;
                    if (userProfile3 != null) {
                        str3 = userProfile3.secondaryName;
                    }
                    strA02 = new Name(str2, str3, null).A02();
                    if (callParticipant != null) {
                        Context context32 = c208239uc.A00;
                        strA02 = context32.getString(2132032043);
                        string = context32.getString(2132032043);
                    }
                    switch (num.intValue()) {
                    }
                    C24750yX.A0F(string2);
                    return string2;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
