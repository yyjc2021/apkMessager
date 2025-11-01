package com.facebook.browser.lite.extensions.mfa.base;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.gson.Gson;
import com.meta.mfa.credentials.CreatePublicKeyCredentialRequest;
import com.meta.mfa.credentials.GetCredentialRequest;
import com.meta.mfa.credentials.SignalAllAcceptedCredentialsRequest;
import com.meta.mfa.credentials.SignalCurrentUserDetailsRequest;
import com.meta.mfa.platform.MfaPlatformCredentialManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165637oT;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22810u3;
import p000X.AbstractC36437HSs;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44815L6u;
import p000X.AbstractC47069Mbn;
import p000X.AbstractC48423N4l;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C05A;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C22460Am0;
import p000X.C24750yX;
import p000X.C29008Dky;
import p000X.C29009Dkz;
import p000X.C41601rw;
import p000X.C43768Kkq;
import p000X.C46533MEf;
import p000X.C46534MEg;
import p000X.C47874Mpj;
import p000X.C47R;
import p000X.C48071Mt6;
import p000X.C50262OIy;
import p000X.C55081RZu;
import p000X.C5I4;
import p000X.C62112rg;
import p000X.C79503mi;
import p000X.EnumC41571rt;
import p000X.EnumC56835SXy;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44213Ksv;
import p000X.LLK;
import p000X.MFV;
import p000X.MMG;
import p000X.MNJ;
import p000X.MQ2;
import p000X.MYU;
import p000X.N6V;
import p000X.NBK;
import p000X.NGH;
import p000X.NKm;
import p000X.NM7;
import p000X.OJ0;
import p000X.OJ3;
import p000X.OJ5;
import p000X.OJ9;
import p000X.OJA;
import p000X.OJB;
import p000X.OQH;
import p000X.OQP;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MfaRequestHandler implements InterfaceC44213Ksv {
    public long A00;
    public MQ2 A01;
    public NKm A02;
    public MfaPlatformCredentialManager A03;
    public String A04;
    public String A05;
    public boolean A06;
    public final Context A07;

    public MfaRequestHandler(Context context, MQ2 mq2, NKm nKm, MYU myu, String str, String str2, long j, boolean z) {
        this.A07 = context;
        this.A02 = nKm;
        this.A00 = 3000L;
        this.A04 = "paypal.com";
        this.A05 = C18M.A00(1786);
        this.A03 = myu.A00(context, nKm, C0RG.A01);
        this.A00 = j;
        this.A04 = str;
        this.A05 = str2;
        this.A01 = mq2;
        this.A06 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(MfaJavaScriptMessageRequest mfaJavaScriptMessageRequest, MfaRequestHandler mfaRequestHandler, C47874Mpj c47874Mpj, InterfaceC09350Kg interfaceC09350Kg) throws MMG {
        C29009Dkz c29009Dkz;
        if (C29009Dkz.A03(13, interfaceC09350Kg)) {
            c29009Dkz = (C29009Dkz) interfaceC09350Kg;
            int i = c29009Dkz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009Dkz.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009Dkz = new C29009Dkz(mfaRequestHandler, interfaceC09350Kg, 13);
            }
        }
        Object objA05 = c29009Dkz.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009Dkz.A00;
        if (i2 == 0) {
            C0AX.A01(objA05);
            String str = mfaJavaScriptMessageRequest.content;
            C5I4 c5i4 = NBK.A00;
            C24750yX.A0G(str, 0);
            CreatePublicKeyCredentialRequest createPublicKeyCredentialRequest = (CreatePublicKeyCredentialRequest) NBK.A00.A00(AbstractC44815L6u.A0k(str, 3), C50262OIy.A00);
            MfaPlatformCredentialManager mfaPlatformCredentialManager = mfaRequestHandler.A03;
            if (mfaPlatformCredentialManager != null) {
                c29009Dkz.A00 = 1;
                objA05 = mfaPlatformCredentialManager.A05(createPublicKeyCredentialRequest, c47874Mpj, c29009Dkz);
                if (objA05 == c0ay) {
                    return c0ay;
                }
            }
            return new C46533MEf(null, null, 1);
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(objA05);
        if (objA05 != null) {
            byte[] bArrA1Z = AbstractC44812L6r.A1Z(NBK.A00.A01(objA05, OJ0.A00));
            C24750yX.A0G(bArrA1Z, 0);
            return new C46534MEg(AbstractC44812L6r.A16(bArrA1Z));
        }
        return new C46533MEf(null, null, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(MfaJavaScriptMessageRequest mfaJavaScriptMessageRequest, MfaRequestHandler mfaRequestHandler, C47874Mpj c47874Mpj, InterfaceC09350Kg interfaceC09350Kg) throws MMG {
        C29009Dkz c29009Dkz;
        if (C29009Dkz.A03(14, interfaceC09350Kg)) {
            c29009Dkz = (C29009Dkz) interfaceC09350Kg;
            int i = c29009Dkz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009Dkz.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009Dkz = new C29009Dkz(mfaRequestHandler, interfaceC09350Kg, 14);
            }
        }
        Object objA02 = c29009Dkz.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009Dkz.A00;
        if (i2 == 0) {
            C0AX.A01(objA02);
            MfaPlatformCredentialManager mfaPlatformCredentialManager = mfaRequestHandler.A03;
            if (mfaPlatformCredentialManager != null) {
                String str = mfaJavaScriptMessageRequest.content;
                C5I4 c5i4 = NBK.A00;
                C24750yX.A0G(str, 0);
                GetCredentialRequest getCredentialRequest = (GetCredentialRequest) NBK.A00.A00(AbstractC44815L6u.A0k(str, 3), OJ3.A00);
                c29009Dkz.A00 = 1;
                objA02 = MfaPlatformCredentialManager.A02(getCredentialRequest, c47874Mpj, mfaPlatformCredentialManager, c29009Dkz);
                if (objA02 == c0ay) {
                    return c0ay;
                }
            }
            return new C46533MEf(null, null, 1);
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(objA02);
        if (objA02 != null) {
            byte[] bArrA1Z = AbstractC44812L6r.A1Z(NBK.A00.A01(objA02, OJ5.A00));
            C24750yX.A0G(bArrA1Z, 0);
            return new C46534MEg(AbstractC44812L6r.A16(bArrA1Z));
        }
        return new C46533MEf(null, null, 1);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:162:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0050 A[Catch: 3mi -> 0x0356, TryCatch #1 {3mi -> 0x0356, blocks: (B:187:0x00b9, B:188:0x00bc, B:171:0x0056, B:173:0x005d, B:283:0x0341, B:285:0x0345, B:287:0x034e, B:288:0x0352, B:197:0x00e9, B:198:0x00ec, B:204:0x010a, B:205:0x010d, B:168:0x0047, B:169:0x004d, B:170:0x0050, B:174:0x0071, B:176:0x007a, B:178:0x007f, B:181:0x0086, B:182:0x00a4, B:184:0x00ad, B:189:0x00bf, B:191:0x00c7, B:192:0x00cf, B:194:0x00d8, B:199:0x00f0, B:201:0x00f9, B:206:0x0111, B:208:0x011a, B:210:0x0124, B:211:0x012b, B:213:0x012f, B:215:0x0172, B:218:0x0178, B:219:0x017b, B:220:0x0184, B:222:0x018c, B:223:0x0199, B:225:0x01a2, B:227:0x01ac, B:228:0x01b3, B:230:0x01b7, B:232:0x01fb, B:235:0x0201, B:236:0x0204, B:237:0x020d, B:239:0x0215, B:241:0x021f, B:243:0x0223, B:245:0x022b, B:263:0x02b9, B:248:0x0237, B:250:0x0242, B:252:0x0250, B:253:0x0294, B:264:0x02bc, B:254:0x0298, B:256:0x02a2, B:258:0x02a6, B:260:0x02ae, B:265:0x02c5, B:267:0x02cd, B:268:0x02d6, B:270:0x02df, B:272:0x02e9, B:273:0x02f0, B:275:0x02f4, B:277:0x0322, B:280:0x0328, B:281:0x0337), top: B:297:0x001f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(MfaJavaScriptMessageRequest mfaJavaScriptMessageRequest, MfaRequestHandler mfaRequestHandler, Map map, InterfaceC09350Kg interfaceC09350Kg) throws MMG {
        C22460Am0 c22460Am0;
        Object c46534MEg;
        String str;
        MQ2 mq2;
        View view;
        View viewFindViewById;
        int i;
        View view2;
        String str2;
        String str3;
        if (C22460Am0.A02(13, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i2 = c22460Am0.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(mfaRequestHandler, interfaceC09350Kg, 13);
            }
        }
        Object objA00 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i3 = c22460Am0.A00;
        try {
            if (i3 == 0) {
                C0AX.A01(objA00);
                String str4 = mfaJavaScriptMessageRequest.type;
                switch (str4.hashCode()) {
                    case -1863974142:
                        if (!str4.equals("webauthn.signalCurrentUserDetails")) {
                            c46534MEg = new C46533MEf(null, null, 1);
                            break;
                        } else {
                            C47874Mpj c47874Mpj = new C47874Mpj(map);
                            if (!mfaRequestHandler.A06) {
                                c46534MEg = new C46533MEf(null, null, 1);
                                break;
                            } else {
                                MfaPlatformCredentialManager mfaPlatformCredentialManager = mfaRequestHandler.A03;
                                if (mfaPlatformCredentialManager != null) {
                                    String str5 = mfaJavaScriptMessageRequest.content;
                                    C5I4 c5i4 = NBK.A00;
                                    C24750yX.A0G(str5, 0);
                                    SignalCurrentUserDetailsRequest signalCurrentUserDetailsRequest = (SignalCurrentUserDetailsRequest) NBK.A00.A00(AbstractC44815L6u.A0k(str5, 3), OJA.A00);
                                    C24750yX.A0G(signalCurrentUserDetailsRequest, 0);
                                    NM7 nm7A04 = mfaPlatformCredentialManager.A04();
                                    C24750yX.A0G(OQP.A00, 3);
                                    Object obj = c47874Mpj.A00.get(MFV.A02);
                                    if (!(obj instanceof String) || (str = (String) obj) == null) {
                                        str = "";
                                    }
                                    String str6 = signalCurrentUserDetailsRequest.userId;
                                    String str7 = signalCurrentUserDetailsRequest.name;
                                    C24750yX.A0G(str6, 1);
                                    C24750yX.A0G(str7, 2);
                                    NM7.A01(nm7A04, str, str6, str7, OQH.A00);
                                }
                                c46534MEg = new C46534MEg("");
                                break;
                            }
                        }
                        break;
                    case -1176748972:
                        if (str4.equals("metadisclaimerfooter.targetids")) {
                            c46534MEg = new C46534MEg(mfaRequestHandler.A05);
                            break;
                        }
                        break;
                    case -1109655586:
                        if (str4.equals("metadisclaimerfooter.state")) {
                            if (C24750yX.areEqual(mfaJavaScriptMessageRequest.content, "show")) {
                                MQ2 mq22 = mfaRequestHandler.A01;
                                if (mq22 != null && (view2 = ((LLK) mq22.A01).A0D) != null) {
                                    viewFindViewById = view2.findViewById(R.id._name_removed__res_0x7f0b10b1);
                                    if (viewFindViewById != null) {
                                        i = 0;
                                        viewFindViewById.setVisibility(i);
                                    } else {
                                        ViewStub viewStub = (ViewStub) view2.findViewById(R.id._name_removed__res_0x7f0b1488);
                                        if (viewStub != null) {
                                            View viewA04 = AbstractC44811L6q.A04(viewStub, C01932._name_removed__res_0x7f1e05f3);
                                            C24750yX.A0C(viewA04);
                                            Context context = mq22.A00;
                                            if (context != null) {
                                                C41601rw c41601rwA0e = AbstractC36437HSs.A0e(context);
                                                View viewA0G = AbstractC22353AkE.A0G(viewA04, R.id._name_removed__res_0x7f0b10b3);
                                                AbstractC165617oR.A11(viewA04, c41601rwA0e.A00(EnumC41571rt.A29));
                                                AbstractC165617oR.A11(viewA0G, c41601rwA0e.A00(EnumC41571rt.A0f));
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                                spannableStringBuilder.append((CharSequence) context.getString(2132030080));
                                                TextView textView = (TextView) AbstractC22353AkE.A0G(viewA04, R.id._name_removed__res_0x7f0b10b2);
                                                textView.setText(spannableStringBuilder);
                                                textView.setTextColor(c41601rwA0e.A00(EnumC41571rt.A1X));
                                                try {
                                                    AbstractC165607oQ.A1E(context, textView, 2132030079);
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }
                                    }
                                }
                                c46534MEg = new C46534MEg("success");
                                break;
                            } else {
                                if (C24750yX.areEqual(mfaJavaScriptMessageRequest.content, "hide") && (mq2 = mfaRequestHandler.A01) != null && (view = ((LLK) mq2.A01).A0D) != null && (viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b10b1)) != null) {
                                    i = 8;
                                    viewFindViewById.setVisibility(i);
                                }
                                c46534MEg = new C46534MEg("success");
                            }
                        }
                        break;
                    case -783637064:
                        if (str4.equals("webauthn.signalAllAcceptedCredentials")) {
                            C47874Mpj c47874Mpj2 = new C47874Mpj(map);
                            if (!mfaRequestHandler.A06) {
                                c46534MEg = new C46533MEf(null, null, 1);
                                break;
                            } else {
                                MfaPlatformCredentialManager mfaPlatformCredentialManager2 = mfaRequestHandler.A03;
                                if (mfaPlatformCredentialManager2 != null) {
                                    String str8 = mfaJavaScriptMessageRequest.content;
                                    C5I4 c5i42 = NBK.A00;
                                    C24750yX.A0G(str8, 0);
                                    C5I4 c5i43 = NBK.A00;
                                    String strA0k = AbstractC44815L6u.A0k(str8, 3);
                                    C47R[] c47rArr = SignalAllAcceptedCredentialsRequest.$childSerializers;
                                    Object objA002 = c5i43.A00(strA0k, OJ9.A00);
                                    C24750yX.A0G(objA002, 0);
                                    NM7 nm7A042 = mfaPlatformCredentialManager2.A04();
                                    Function0 function0A06 = mfaPlatformCredentialManager2.A06();
                                    OQP oqp = OQP.A00;
                                    C24750yX.A0G(oqp, 3);
                                    C48071Mt6 c48071Mt6 = new C48071Mt6();
                                    c48071Mt6.A00 = nm7A042;
                                    c48071Mt6.A01 = function0A06;
                                    c48071Mt6.A02 = oqp;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    C43768Kkq c43768Kkq = new C43768Kkq(objA002, 2);
                                    Object obj2 = c47874Mpj2.A00.get(MFV.A02);
                                    if (!(obj2 instanceof String) || (str2 = (String) obj2) == null) {
                                        str2 = "";
                                    }
                                    C48071Mt6.A00(c48071Mt6, str2, c43768Kkq);
                                }
                                c46534MEg = new C46534MEg("");
                                break;
                            }
                        }
                        break;
                    case -762068161:
                        if (str4.equals("pollingduration.get")) {
                            c46534MEg = new C46534MEg(String.valueOf(mfaRequestHandler.A00));
                            break;
                        }
                        break;
                    case -497055363:
                        if (str4.equals("webauthn.signalUnknownCredential")) {
                            C47874Mpj c47874Mpj3 = new C47874Mpj(map);
                            if (!mfaRequestHandler.A06) {
                                c46534MEg = new C46533MEf(null, null, 1);
                                break;
                            } else {
                                MfaPlatformCredentialManager mfaPlatformCredentialManager3 = mfaRequestHandler.A03;
                                if (mfaPlatformCredentialManager3 != null) {
                                    String str9 = mfaJavaScriptMessageRequest.content;
                                    C5I4 c5i44 = NBK.A00;
                                    C24750yX.A0G(str9, 0);
                                    Object objA003 = NBK.A00.A00(AbstractC44815L6u.A0k(str9, 3), OJB.A00);
                                    C24750yX.A0G(objA003, 0);
                                    NM7 nm7A043 = mfaPlatformCredentialManager3.A04();
                                    Function0 function0A062 = mfaPlatformCredentialManager3.A06();
                                    OQP oqp2 = OQP.A00;
                                    C24750yX.A0G(oqp2, 3);
                                    C48071Mt6 c48071Mt62 = new C48071Mt6();
                                    c48071Mt62.A00 = nm7A043;
                                    c48071Mt62.A01 = function0A062;
                                    c48071Mt62.A02 = oqp2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    C43768Kkq c43768Kkq2 = new C43768Kkq(objA003, 3);
                                    Object obj3 = c47874Mpj3.A00.get(MFV.A02);
                                    if (!(obj3 instanceof String) || (str3 = (String) obj3) == null) {
                                        str3 = "";
                                    }
                                    C48071Mt6.A00(c48071Mt62, str3, c43768Kkq2);
                                }
                                c46534MEg = new C46534MEg("");
                                break;
                            }
                        }
                        break;
                    case -417943176:
                        if (str4.equals("webauthn.create")) {
                            C47874Mpj c47874Mpj4 = new C47874Mpj(map);
                            c22460Am0.A01 = mfaJavaScriptMessageRequest;
                            c22460Am0.A00 = 1;
                            objA00 = A00(mfaJavaScriptMessageRequest, mfaRequestHandler, c47874Mpj4, c22460Am0);
                            if (objA00 == c0ay) {
                                return c0ay;
                            }
                            c46534MEg = (MNJ) objA00;
                            break;
                        }
                        c46534MEg = new C46533MEf(null, null, 1);
                        break;
                    case 766685274:
                        if (str4.equals("webauthn.get")) {
                            C47874Mpj c47874Mpj5 = new C47874Mpj(map);
                            c22460Am0.A01 = mfaJavaScriptMessageRequest;
                            c22460Am0.A00 = 2;
                            objA00 = A01(mfaJavaScriptMessageRequest, mfaRequestHandler, c47874Mpj5, c22460Am0);
                            if (objA00 == c0ay) {
                                return c0ay;
                            }
                            c46534MEg = (MNJ) objA00;
                            break;
                        }
                        c46534MEg = new C46533MEf(null, null, 1);
                        break;
                    case 965564805:
                        if (str4.equals("metadisclaimerfooter.eligibledomains")) {
                            c46534MEg = new C46534MEg(mfaRequestHandler.A04);
                            break;
                        }
                        break;
                    case 1122359361:
                        if (str4.equals("webauthn.isUserVerifyingPlatformAuthenticatorAvailable")) {
                            c22460Am0.A01 = mfaJavaScriptMessageRequest;
                            c22460Am0.A00 = 3;
                            objA00 = A03(mfaRequestHandler, c22460Am0);
                            if (objA00 == c0ay) {
                                return c0ay;
                            }
                            c46534MEg = (MNJ) objA00;
                            break;
                        }
                        c46534MEg = new C46533MEf(null, null, 1);
                        break;
                    case 1722379964:
                        if (str4.equals("webauthn.isImmediateMediationAvailable")) {
                            MfaPlatformCredentialManager mfaPlatformCredentialManager4 = mfaRequestHandler.A03;
                            boolean z = false;
                            if (mfaPlatformCredentialManager4 != null && mfaPlatformCredentialManager4.A02.A02) {
                                z = true;
                            }
                            byte[] bArrA1Z = AbstractC44812L6r.A1Z(NBK.A00.A01(Boolean.valueOf(z), C55081RZu.A01));
                            C24750yX.A0G(bArrA1Z, 0);
                            c46534MEg = new C46534MEg(AbstractC44812L6r.A16(bArrA1Z));
                            break;
                        }
                        break;
                }
            } else if (i3 == 1) {
                mfaJavaScriptMessageRequest = (MfaJavaScriptMessageRequest) c22460Am0.A01;
                C0AX.A01(objA00);
                c46534MEg = (MNJ) objA00;
            } else if (i3 == 2) {
                mfaJavaScriptMessageRequest = (MfaJavaScriptMessageRequest) c22460Am0.A01;
                C0AX.A01(objA00);
                c46534MEg = (MNJ) objA00;
            } else {
                if (i3 != 3) {
                    throw AnonymousClass001.A0N();
                }
                mfaJavaScriptMessageRequest = (MfaJavaScriptMessageRequest) c22460Am0.A01;
                C0AX.A01(objA00);
                c46534MEg = (MNJ) objA00;
            }
            AbstractC93754aD.A1N(c46534MEg, mfaJavaScriptMessageRequest, 1);
            if (c46534MEg instanceof C46534MEg) {
                return new MfaJavaScriptMessageResponse(mfaJavaScriptMessageRequest.f3500id, mfaJavaScriptMessageRequest.type, System.currentTimeMillis(), ((C46534MEg) c46534MEg).A00, null);
            }
            if (c46534MEg instanceof C46533MEf) {
                return AbstractC48423N4l.A00(mfaJavaScriptMessageRequest, ((C46533MEf) c46534MEg).A00);
            }
            throw C18N.A16();
        } catch (C79503mi unused2) {
            return AbstractC48423N4l.A00(mfaJavaScriptMessageRequest, new MMG("WrongFormatError", null, false));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(MfaRequestHandler mfaRequestHandler, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009Dkz;
        if (C29009Dkz.A03(12, interfaceC09350Kg)) {
            c29009Dkz = (C29009Dkz) interfaceC09350Kg;
            int i = c29009Dkz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009Dkz.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009Dkz = new C29009Dkz(mfaRequestHandler, interfaceC09350Kg, 12);
            }
        }
        Object objValueOf = c29009Dkz.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009Dkz.A00;
        boolean z = false;
        if (i2 == 0) {
            C0AX.A01(objValueOf);
            MfaPlatformCredentialManager mfaPlatformCredentialManager = mfaRequestHandler.A03;
            if (mfaPlatformCredentialManager != null) {
                c29009Dkz.A00 = 1;
                objValueOf = Boolean.valueOf(mfaPlatformCredentialManager.A03.A00());
                if (objValueOf == c0ay) {
                    return c0ay;
                }
            }
            byte[] bArrA1Z = AbstractC44812L6r.A1Z(NBK.A00.A01(Boolean.valueOf(z), C55081RZu.A01));
            C24750yX.A0G(bArrA1Z, 0);
            return new C46534MEg(AbstractC44812L6r.A16(bArrA1Z));
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(objValueOf);
        if (AnonymousClass001.A1U(objValueOf)) {
            z = true;
        }
        byte[] bArrA1Z2 = AbstractC44812L6r.A1Z(NBK.A00.A01(Boolean.valueOf(z), C55081RZu.A01));
        C24750yX.A0G(bArrA1Z2, 0);
        return new C46534MEg(AbstractC44812L6r.A16(bArrA1Z2));
    }

    private final void A04(MfaJavaScriptMessageRequest mfaJavaScriptMessageRequest, Map map) {
        if (C24750yX.areEqual(mfaJavaScriptMessageRequest.type, "webauthn.get")) {
            String str = mfaJavaScriptMessageRequest.content;
            C5I4 c5i4 = NBK.A00;
            C24750yX.A0G(str, 0);
            GetCredentialRequest getCredentialRequest = (GetCredentialRequest) NBK.A00.A00(AbstractC44815L6u.A0k(str, 3), OJ3.A00);
            MfaPlatformCredentialManager mfaPlatformCredentialManager = this.A03;
            if (mfaPlatformCredentialManager != null && mfaPlatformCredentialManager.A02.A02 && C24750yX.areEqual(getCredentialRequest.publicKey.mediation, "immediate")) {
                map.put("mediation_option", "immediate");
            }
            map.put("is_allowcredentialIds_empty", String.valueOf(getCredentialRequest.publicKey.allowCredentials.isEmpty()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x017e A[PHI: r1 r4 r5 r6 r7 r8
      0x017e: PHI (r1v8 com.facebook.browser.lite.extensions.mfa.base.MfaJavaScriptMessageRequest) = 
      (r1v5 com.facebook.browser.lite.extensions.mfa.base.MfaJavaScriptMessageRequest)
      (r1v14 com.facebook.browser.lite.extensions.mfa.base.MfaJavaScriptMessageRequest)
     binds: [B:141:0x017c, B:136:0x0151] A[DONT_GENERATE, DONT_INLINE]
      0x017e: PHI (r4v14 com.facebook.browser.lite.extensions.mfa.base.MfaRequestHandler) = 
      (r4v11 com.facebook.browser.lite.extensions.mfa.base.MfaRequestHandler)
      (r4v16 com.facebook.browser.lite.extensions.mfa.base.MfaRequestHandler)
     binds: [B:141:0x017c, B:136:0x0151] A[DONT_GENERATE, DONT_INLINE]
      0x017e: PHI (r5v4 java.lang.Object) = (r5v2 java.lang.Object), (r5v6 java.lang.Object) binds: [B:141:0x017c, B:136:0x0151] A[DONT_GENERATE, DONT_INLINE]
      0x017e: PHI (r6v6 java.lang.String) = (r6v3 java.lang.String), (r6v9 java.lang.String) binds: [B:141:0x017c, B:136:0x0151] A[DONT_GENERATE, DONT_INLINE]
      0x017e: PHI (r7v6 java.lang.String) = (r7v3 java.lang.String), (r7v7 java.lang.String) binds: [B:141:0x017c, B:136:0x0151] A[DONT_GENERATE, DONT_INLINE]
      0x017e: PHI (r8v12 java.lang.Exception) = (r8v18 java.lang.Exception), (r8v19 java.lang.Exception) binds: [B:141:0x017c, B:136:0x0151] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x003f  */
    @Override // p000X.InterfaceC44213Ksv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object BQm(String str, String str2, String str3, InterfaceC09350Kg interfaceC09350Kg) {
        C29008Dky c29008Dky;
        MfaJavaScriptMessageRequest mfaJavaScriptMessageRequest;
        MfaRequestHandler mfaRequestHandler;
        NKm nKm;
        MfaJavaScriptMessageResponse mfaJavaScriptMessageResponseA00;
        Exception exc;
        Exception exc2;
        NKm nKm2;
        NKm nKm3;
        String str4 = str2;
        String str5 = str3;
        if (C29008Dky.A02(2, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29008Dky.A00 = i - Integer.MIN_VALUE;
            } else {
                c29008Dky = new C29008Dky(this, interfaceC09350Kg, 2);
            }
        }
        Object objA02 = c29008Dky.A05;
        Object objA01 = C0AY.A02;
        int i2 = c29008Dky.A00;
        if (i2 == 0) {
            C0AX.A01(objA02);
            C24750yX.A0G(str, 0);
            Object objA06 = new Gson().A06(str, MfaJavaScriptMessageRequest.class);
            C24750yX.A0C(objA06);
            mfaJavaScriptMessageRequest = (MfaJavaScriptMessageRequest) objA06;
            String strA00 = AbstractC47069Mbn.A00(str4);
            if (strA00 == null) {
                strA00 = "";
            }
            Map mapA0x = C18O.A0x(MFV.A02, strA00);
            if (!NGH.A01.contains(mfaJavaScriptMessageRequest.type) && (nKm = this.A02) != null) {
                String str6 = mfaJavaScriptMessageRequest.type;
                C24750yX.A0G(str6, 1);
                C03R c03rA17 = C18N.A17("request", str);
                MfaPlatformCredentialManager mfaPlatformCredentialManager = this.A03;
                LinkedHashMap linkedHashMapA0w = AbstractC165637oT.A0w("isCrossAppCredentialShareEnabled", mfaPlatformCredentialManager != null ? String.valueOf(mfaPlatformCredentialManager.A02.A00) : XplatRemoteAsset.UNKNOWN, c03rA17);
                A04(mfaJavaScriptMessageRequest, linkedHashMapA0w);
                String str7 = nKm.A02;
                N6V.A01(str7);
                EnumC56835SXy enumC56835SXy = EnumC56835SXy.A0M;
                N6V.A00(enumC56835SXy);
                C62112rg c62112rgA0A = C18O.A0A(nKm.A00, "client_load_mfarequest_init");
                if (c62112rgA0A.isSampled()) {
                    AbstractC93734aB.A1L(c62112rgA0A, str7);
                    AbstractC44813L6s.A0x(enumC56835SXy, c62112rgA0A);
                    AbstractC44813L6s.A0y(NKm.A01(nKm, strA00, str5, str6), c62112rgA0A, linkedHashMapA0w);
                }
            }
            try {
                c29008Dky.A01 = this;
                C29008Dky.A00(str4, str5, mfaJavaScriptMessageRequest, c29008Dky, 1);
                objA02 = A02(mfaJavaScriptMessageRequest, this, mapA0x, c29008Dky);
                if (objA02 != objA01) {
                    mfaRequestHandler = this;
                }
            } catch (C79503mi e) {
                e = e;
                mfaRequestHandler = this;
                objA01 = AbstractC48423N4l.A01(AbstractC48423N4l.A00(mfaJavaScriptMessageRequest, new MMG("WrongFormatError", null, false)));
                exc2 = e;
                nKm2 = mfaRequestHandler.A02;
                if (nKm2 != null) {
                }
                return objA01;
            } catch (MMG e2) {
                e = e2;
                mfaRequestHandler = this;
                mfaJavaScriptMessageResponseA00 = AbstractC48423N4l.A00(mfaJavaScriptMessageRequest, e);
                exc = e;
                objA01 = AbstractC48423N4l.A01(mfaJavaScriptMessageResponseA00);
                exc2 = exc;
                if (!NGH.A01.contains(mfaJavaScriptMessageRequest.type)) {
                }
                return objA01;
            } catch (Exception e3) {
                e = e3;
                mfaRequestHandler = this;
                mfaJavaScriptMessageResponseA00 = AbstractC48423N4l.A00(mfaJavaScriptMessageRequest, new MMG("NotAllowedError", null, false));
                exc = e;
                objA01 = AbstractC48423N4l.A01(mfaJavaScriptMessageResponseA00);
                exc2 = exc;
                if (!NGH.A01.contains(mfaJavaScriptMessageRequest.type)) {
                }
                return objA01;
            }
            return objA01;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        mfaJavaScriptMessageRequest = (MfaJavaScriptMessageRequest) c29008Dky.A04;
        str5 = (String) c29008Dky.A03;
        str4 = (String) c29008Dky.A02;
        mfaRequestHandler = (MfaRequestHandler) c29008Dky.A01;
        try {
            C0AX.A01(objA02);
        } catch (C79503mi e4) {
            e = e4;
            objA01 = AbstractC48423N4l.A01(AbstractC48423N4l.A00(mfaJavaScriptMessageRequest, new MMG("WrongFormatError", null, false)));
            exc2 = e;
            nKm2 = mfaRequestHandler.A02;
            if (nKm2 != null) {
                String str8 = mfaJavaScriptMessageRequest.type;
                String strA002 = AbstractC47069Mbn.A00(str4);
                C24750yX.A0G(str8, 1);
                C03R c03rA172 = C18N.A17("response", objA01);
                MfaPlatformCredentialManager mfaPlatformCredentialManager2 = mfaRequestHandler.A03;
                LinkedHashMap linkedHashMapA0w2 = AbstractC165637oT.A0w("isCrossAppCredentialShareEnabled", mfaPlatformCredentialManager2 != null ? String.valueOf(mfaPlatformCredentialManager2.A02.A00) : XplatRemoteAsset.UNKNOWN, c03rA172);
                mfaRequestHandler.A04(mfaJavaScriptMessageRequest, linkedHashMapA0w2);
                C24750yX.A0G(linkedHashMapA0w2, 1);
                String str9 = nKm2.A02;
                N6V.A01(str9);
                EnumC56835SXy enumC56835SXy2 = EnumC56835SXy.A0M;
                N6V.A00(enumC56835SXy2);
                C62112rg c62112rgA0A2 = C18O.A0A(nKm2.A00, "client_load_mfarequest_fail");
                if (c62112rgA0A2.isSampled()) {
                    AbstractC93734aB.A1L(c62112rgA0A2, str9);
                    AbstractC44813L6s.A0x(enumC56835SXy2, c62112rgA0A2);
                    AbstractC44810L6p.A1A(NKm.A01(nKm2, strA002, str5, str8), c62112rgA0A2);
                    String message = exc2.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    c62112rgA0A2.A7f("error_message", message);
                    c62112rgA0A2.A7f("error_stacktrace", AbstractC22810u3.A00(exc2));
                    AbstractC44811L6q.A0y(c62112rgA0A2, linkedHashMapA0w2);
                    return objA01;
                }
            }
            return objA01;
        } catch (MMG e5) {
            e = e5;
            mfaJavaScriptMessageResponseA00 = AbstractC48423N4l.A00(mfaJavaScriptMessageRequest, e);
            exc = e;
            objA01 = AbstractC48423N4l.A01(mfaJavaScriptMessageResponseA00);
            exc2 = exc;
            if (!NGH.A01.contains(mfaJavaScriptMessageRequest.type)) {
                nKm2 = mfaRequestHandler.A02;
                if (nKm2 != null) {
                }
            }
            return objA01;
        } catch (Exception e6) {
            e = e6;
            mfaJavaScriptMessageResponseA00 = AbstractC48423N4l.A00(mfaJavaScriptMessageRequest, new MMG("NotAllowedError", null, false));
            exc = e;
            objA01 = AbstractC48423N4l.A01(mfaJavaScriptMessageResponseA00);
            exc2 = exc;
            if (!NGH.A01.contains(mfaJavaScriptMessageRequest.type)) {
            }
            return objA01;
        }
        String strA01 = AbstractC48423N4l.A01((MfaJavaScriptMessageResponse) objA02);
        if (!NGH.A01.contains(mfaJavaScriptMessageRequest.type) && (nKm3 = mfaRequestHandler.A02) != null) {
            String str10 = mfaJavaScriptMessageRequest.type;
            String strA003 = AbstractC47069Mbn.A00(str4);
            C24750yX.A0G(str10, 1);
            C03R c03rA173 = C18N.A17("response", strA01);
            MfaPlatformCredentialManager mfaPlatformCredentialManager3 = mfaRequestHandler.A03;
            LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC22356AkH.A1b("isCrossAppCredentialShareEnabled", mfaPlatformCredentialManager3 != null ? String.valueOf(mfaPlatformCredentialManager3.A02.A00) : XplatRemoteAsset.UNKNOWN, c03rA173));
            mfaRequestHandler.A04(mfaJavaScriptMessageRequest, linkedHashMapA07);
            String str11 = nKm3.A02;
            N6V.A01(str11);
            EnumC56835SXy enumC56835SXy3 = EnumC56835SXy.A0M;
            N6V.A00(enumC56835SXy3);
            C62112rg c62112rgA0A3 = C18O.A0A(nKm3.A00, "client_load_mfarequest_success");
            if (c62112rgA0A3.isSampled()) {
                AbstractC93734aB.A1L(c62112rgA0A3, str11);
                AbstractC44813L6s.A0x(enumC56835SXy3, c62112rgA0A3);
                AbstractC44813L6s.A0y(NKm.A01(nKm3, strA003, str5, str10), c62112rgA0A3, linkedHashMapA07);
                return strA01;
            }
        }
        return strA01;
    }
}
