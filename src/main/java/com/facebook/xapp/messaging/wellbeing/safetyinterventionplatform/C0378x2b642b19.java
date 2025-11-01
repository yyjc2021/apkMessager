package com.facebook.xapp.messaging.wellbeing.safetyinterventionplatform;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.wellbeing.safetyinterventionplatform.p119ui.bottomsheet.SafetyInterventionBottomSheetFragment;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000X.A81;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165597oP;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC32583FQh;
import p000X.AbstractC32584FQi;
import p000X.AbstractC32954Ffw;
import p000X.AbstractC42831uN;
import p000X.AbstractC62092re;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BT1;
import p000X.BTI;
import p000X.BTK;
import p000X.BTL;
import p000X.BTP;
import p000X.BTR;
import p000X.C02M;
import p000X.C03R;
import p000X.C05A;
import p000X.C0A8;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C140216hF;
import p000X.C140386hZ;
import p000X.C166577qU;
import p000X.C168707uh;
import p000X.C186298pl;
import p000X.C18N;
import p000X.C18P;
import p000X.C1BN;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C207219sU;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C30259EFm;
import p000X.C33999Fzf;
import p000X.C36193HIv;
import p000X.C36223HJz;
import p000X.C36872Heh;
import p000X.C42811uK;
import p000X.C7rN;
import p000X.C7s6;
import p000X.C9AG;
import p000X.CHG;
import p000X.ECr;
import p000X.EG9;
import p000X.EnumC32491FMj;
import p000X.EnumC32507FNb;
import p000X.FGL;
import p000X.FGM;
import p000X.FGN;
import p000X.FGO;
import p000X.FGP;
import p000X.FQ2;
import p000X.FQ3;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;
import p000X.L9D;
import p000X.ViewOnClickListenerC34487GaK;

@DebugMetadata(m488c = "com.facebook.xapp.messaging.wellbeing.safetyinterventionplatform.SafetyInterventionsApiManager$fetchInterventionsAndEvaluateForThread$1", m489f = "SafetyInterventionsApiManager.kt", i = {}, m490l = {101, 122}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: com.facebook.xapp.messaging.wellbeing.safetyinterventionplatform.SafetyInterventionsApiManager$fetchInterventionsAndEvaluateForThread$1 */
/* loaded from: classes7.dex */
public final class C0378x2b642b19 extends C0NU implements Function2 {
    public final /* synthetic */ String $clientSessionId;
    public final /* synthetic */ C0X0 $fragmentManager;
    public final /* synthetic */ boolean $isMessageRequestFolder;
    public final /* synthetic */ Capabilities $otherUserCapabilities;
    public final /* synthetic */ Capabilities $threadCapabilities;
    public final /* synthetic */ C186298pl $threadIdentifier;
    public final /* synthetic */ int $threadType;
    public int label;
    public final /* synthetic */ C166577qU this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C0378x2b642b19(C0X0 c0x0, C186298pl c186298pl, Capabilities capabilities, Capabilities capabilities2, C166577qU c166577qU, String str, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z) {
        super(2, interfaceC09350Kg);
        this.this$0 = c166577qU;
        this.$threadIdentifier = c186298pl;
        this.$isMessageRequestFolder = z;
        this.$threadCapabilities = capabilities;
        this.$otherUserCapabilities = capabilities2;
        this.$clientSessionId = str;
        this.$threadType = i;
        this.$fragmentManager = c0x0;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C166577qU c166577qU = this.this$0;
        C186298pl c186298pl = this.$threadIdentifier;
        boolean z = this.$isMessageRequestFolder;
        return new C0378x2b642b19(this.$fragmentManager, c186298pl, this.$threadCapabilities, this.$otherUserCapabilities, c166577qU, this.$clientSessionId, interfaceC09350Kg, this.$threadType, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C0378x2b642b19) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0314 A[Catch: all -> 0x05f9, TryCatch #1 {all -> 0x05f9, blocks: (B:125:0x0309, B:127:0x030d, B:128:0x0310, B:130:0x0314, B:133:0x031c, B:134:0x0334, B:136:0x0349, B:138:0x034f, B:140:0x035b, B:142:0x0365, B:144:0x0370, B:146:0x0378, B:148:0x0382, B:150:0x038e, B:152:0x039a, B:154:0x03b3, B:156:0x0405, B:157:0x040d, B:159:0x0411, B:161:0x0415, B:163:0x0421, B:165:0x0427, B:166:0x042f, B:168:0x0435, B:170:0x0456, B:172:0x045a, B:174:0x0460, B:180:0x0475, B:182:0x047d, B:194:0x04d6, B:183:0x0498, B:186:0x04a2, B:187:0x04bb, B:189:0x04c3, B:197:0x04e7, B:224:0x05f8, B:199:0x04f0, B:200:0x04fc, B:202:0x0502, B:206:0x050c, B:208:0x055f, B:210:0x0563, B:212:0x0572, B:213:0x0579, B:215:0x0583, B:216:0x0585, B:218:0x05b2, B:16:0x0045, B:18:0x0049, B:19:0x004c, B:20:0x0062, B:22:0x0068, B:24:0x0073, B:25:0x0077, B:27:0x007b, B:28:0x007f, B:30:0x0083, B:31:0x0088, B:32:0x008d, B:33:0x009b, B:35:0x00a1, B:37:0x00ac, B:38:0x00b0, B:40:0x00b4, B:41:0x00b8, B:43:0x00bc, B:44:0x00c1, B:45:0x00c6, B:98:0x0248, B:122:0x02e5, B:223:0x05f5, B:13:0x0021), top: B:230:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x031c A[Catch: all -> 0x05f9, TryCatch #1 {all -> 0x05f9, blocks: (B:125:0x0309, B:127:0x030d, B:128:0x0310, B:130:0x0314, B:133:0x031c, B:134:0x0334, B:136:0x0349, B:138:0x034f, B:140:0x035b, B:142:0x0365, B:144:0x0370, B:146:0x0378, B:148:0x0382, B:150:0x038e, B:152:0x039a, B:154:0x03b3, B:156:0x0405, B:157:0x040d, B:159:0x0411, B:161:0x0415, B:163:0x0421, B:165:0x0427, B:166:0x042f, B:168:0x0435, B:170:0x0456, B:172:0x045a, B:174:0x0460, B:180:0x0475, B:182:0x047d, B:194:0x04d6, B:183:0x0498, B:186:0x04a2, B:187:0x04bb, B:189:0x04c3, B:197:0x04e7, B:224:0x05f8, B:199:0x04f0, B:200:0x04fc, B:202:0x0502, B:206:0x050c, B:208:0x055f, B:210:0x0563, B:212:0x0572, B:213:0x0579, B:215:0x0583, B:216:0x0585, B:218:0x05b2, B:16:0x0045, B:18:0x0049, B:19:0x004c, B:20:0x0062, B:22:0x0068, B:24:0x0073, B:25:0x0077, B:27:0x007b, B:28:0x007f, B:30:0x0083, B:31:0x0088, B:32:0x008d, B:33:0x009b, B:35:0x00a1, B:37:0x00ac, B:38:0x00b0, B:40:0x00b4, B:41:0x00b8, B:43:0x00bc, B:44:0x00c1, B:45:0x00c6, B:98:0x0248, B:122:0x02e5, B:223:0x05f5, B:13:0x0021), top: B:230:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0334 A[Catch: all -> 0x05f9, TryCatch #1 {all -> 0x05f9, blocks: (B:125:0x0309, B:127:0x030d, B:128:0x0310, B:130:0x0314, B:133:0x031c, B:134:0x0334, B:136:0x0349, B:138:0x034f, B:140:0x035b, B:142:0x0365, B:144:0x0370, B:146:0x0378, B:148:0x0382, B:150:0x038e, B:152:0x039a, B:154:0x03b3, B:156:0x0405, B:157:0x040d, B:159:0x0411, B:161:0x0415, B:163:0x0421, B:165:0x0427, B:166:0x042f, B:168:0x0435, B:170:0x0456, B:172:0x045a, B:174:0x0460, B:180:0x0475, B:182:0x047d, B:194:0x04d6, B:183:0x0498, B:186:0x04a2, B:187:0x04bb, B:189:0x04c3, B:197:0x04e7, B:224:0x05f8, B:199:0x04f0, B:200:0x04fc, B:202:0x0502, B:206:0x050c, B:208:0x055f, B:210:0x0563, B:212:0x0572, B:213:0x0579, B:215:0x0583, B:216:0x0585, B:218:0x05b2, B:16:0x0045, B:18:0x0049, B:19:0x004c, B:20:0x0062, B:22:0x0068, B:24:0x0073, B:25:0x0077, B:27:0x007b, B:28:0x007f, B:30:0x0083, B:31:0x0088, B:32:0x008d, B:33:0x009b, B:35:0x00a1, B:37:0x00ac, B:38:0x00b0, B:40:0x00b4, B:41:0x00b8, B:43:0x00bc, B:44:0x00c1, B:45:0x00c6, B:98:0x0248, B:122:0x02e5, B:223:0x05f5, B:13:0x0021), top: B:230:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04d0  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayListA0t;
        C7rN c7rN;
        C186298pl c186298pl;
        int i;
        int i2;
        C7rN c7rN2;
        C186298pl c186298pl2;
        String str;
        MailboxNullable mailboxNullable;
        FGP fgp;
        BTP btp;
        BTP btp2;
        String str2;
        List<BTP> list;
        BTL btl;
        Object objA00 = obj;
        C0AY c0ay = C0AY.A02;
        int i3 = this.label;
        try {
        } catch (Throwable th) {
            ((C7s6) C273418w.A0D(this.this$0.A07)).A03(this.$threadIdentifier, String.valueOf(th.getMessage()), this.$clientSessionId, null, this.$threadType);
        }
        try {
            try {
                if (i3 == 0) {
                    if (objA00 instanceof C0AK) {
                        C0AX.A01(objA00);
                    }
                    C166577qU c166577qU = this.this$0;
                    C186298pl c186298pl3 = this.$threadIdentifier;
                    FbUserSession fbUserSession = c166577qU.A02;
                    boolean z = this.$isMessageRequestFolder;
                    Capabilities capabilities = this.$threadCapabilities;
                    Capabilities capabilities2 = this.$otherUserCapabilities;
                    String str3 = this.$clientSessionId;
                    int i4 = this.$threadType;
                    this.label = 1;
                    objA00 = AbstractC42831uN.A00(this, new SafetyInterventionsApiManager$fetchInterventions$2(fbUserSession, c186298pl3, capabilities, capabilities2, c166577qU, str3, null, i4, z));
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        if (objA00 instanceof C0AK) {
                            C0AX.A01(objA00);
                        }
                        mailboxNullable = (MailboxNullable) objA00;
                        if ((mailboxNullable == null ? (C140386hZ) mailboxNullable.value : null) != null) {
                            ((C7s6) C273418w.A0D(this.this$0.A07)).A03(this.$threadIdentifier, "Failed to evaluate safety interventions for thread", this.$clientSessionId, null, this.$threadType);
                        } else {
                            C166577qU c166577qU2 = this.this$0;
                            C140386hZ c140386hZ = (C140386hZ) mailboxNullable.value;
                            C186298pl c186298pl4 = this.$threadIdentifier;
                            C0X0 c0x0 = this.$fragmentManager;
                            int i5 = this.$threadType;
                            C24750yX.A0G(c186298pl4, 1);
                            if (c140386hZ != null && C18N.A04(c140386hZ) >= 1) {
                                Long nullableLong = c140386hZ.mResultSet.getNullableLong(0, 4);
                                if (nullableLong == null || nullableLong.longValue() == -1) {
                                    nullableLong = null;
                                }
                                Long nullableLong2 = c140386hZ.mResultSet.getNullableLong(0, 3);
                                long j = c186298pl4.A00;
                                if (nullableLong2 != null && nullableLong2.longValue() == j && C24750yX.areEqual(nullableLong, (Long) c186298pl4.A01)) {
                                    String strA16 = AbstractC93734aB.A16(c140386hZ, 0, 1);
                                    String strA162 = AbstractC93734aB.A16(c140386hZ, 0, 2);
                                    if (c0x0 != null && C24750yX.areEqual(strA162, EnumC32491FMj.BOTTOM_SHEET.toString())) {
                                        C273418w.A0G(c166577qU2.A06);
                                        C1BN.A0A();
                                        if (C18N.A1V(C1DO.A0A, C1CO.A03(), 72340108397515016L)) {
                                            String strA0z = AbstractC22357AkI.A0z(c140386hZ, 0);
                                            String strA10 = AbstractC22357AkI.A10(c140386hZ, 0);
                                            C207219sU c207219sU = (C207219sU) C273418w.A0D(c166577qU2.A0A);
                                            Context context = c166577qU2.A01;
                                            FbUserSession fbUserSession2 = c166577qU2.A02;
                                            C24750yX.A0F(strA16);
                                            C24750yX.A0F(strA0z);
                                            C24750yX.A0F(strA10);
                                            AbstractC22361AkM.A0y(2, strA16, strA0z, strA10);
                                            AbstractC272018e.A05(66609);
                                            C166577qU c166577qU3 = new C166577qU(fbUserSession2, context);
                                            Map map = (Map) ((C168707uh) C1C7.A02(null, fbUserSession2, 66674)).A00.get(c186298pl4);
                                            AbstractC32954Ffw abstractC32954Ffw = map != null ? (AbstractC32954Ffw) map.get(strA16) : null;
                                            if ((abstractC32954Ffw instanceof FGP) && (fgp = (FGP) abstractC32954Ffw) != null) {
                                                String str4 = fgp.A08;
                                                String str5 = fgp.A07;
                                                BTR btr = fgp.A01;
                                                if (btr == null || (list = (List) btr.A00) == null) {
                                                    btp = null;
                                                    btp2 = null;
                                                } else {
                                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                                    for (BTP btp3 : list) {
                                                        C33999Fzf c33999Fzf = (C33999Fzf) c207219sU.A01.A00.get();
                                                        C24750yX.A0G(btp3, 2);
                                                        String str6 = btp3.A02;
                                                        Integer num = (Integer) btp3.A01;
                                                        AbstractC32583FQh abstractC32583FQh = (AbstractC32583FQh) btp3.A00;
                                                        if (abstractC32583FQh == null) {
                                                            btl = null;
                                                        } else {
                                                            if (!(abstractC32583FQh instanceof FGL)) {
                                                                throw C18N.A16();
                                                            }
                                                            FGL fgl = (FGL) abstractC32583FQh;
                                                            String str7 = fgl.A00;
                                                            if (str7 != null) {
                                                                String str8 = fgl.A01;
                                                                int iHashCode = str7.hashCode();
                                                                if (iHashCode != -1905312150) {
                                                                    if (iHashCode != -1153145213) {
                                                                        btl = (iHashCode == 63294829 && str7.equals("BLOKS")) ? new BTL(str7, (Function0) new C36193HIv(c0x0, context, c186298pl4, c33999Fzf, strA16, 6), 9, false) : null;
                                                                    } else if (str7.equals("EXTERNAL_PAGE") && str8 != null) {
                                                                        btl = new BTL(str7, (Function0) new L9D(context, c33999Fzf, fbUserSession2, str8, 12), 9, false);
                                                                    }
                                                                } else if (str7.equals("DISMISS")) {
                                                                    btl = new BTL(str7, (Function0) C36223HJz.A00, 9, true);
                                                                }
                                                            }
                                                        }
                                                        if (str6 != null && btl != null) {
                                                            arrayListA0t2.add(new BTP(btl, num, str6));
                                                        }
                                                    }
                                                    btp = (BTP) AbstractC12100Xa.A0a(arrayListA0t2, 0);
                                                    btp2 = (BTP) AbstractC12100Xa.A0a(arrayListA0t2, 1);
                                                }
                                                if (str4.length() != 0 && str5.length() != 0 && btp != null && btp2 != null) {
                                                    String str9 = btp.A02;
                                                    A81 a81 = new A81(c186298pl4, btp, c207219sU, strA0z, strA10, strA16, i5, 0);
                                                    boolean z2 = ((BTL) btp.A00).A01;
                                                    String str10 = btp2.A02;
                                                    A81 a812 = new A81(c186298pl4, btp2, c207219sU, strA0z, strA10, strA16, i5, 1);
                                                    boolean z3 = ((BTL) btp2.A00).A01;
                                                    ViewOnClickListenerC34487GaK viewOnClickListenerC34487GaK = new ViewOnClickListenerC34487GaK(c186298pl4, c166577qU3, strA16, strA0z, strA10, i5);
                                                    C273418w.A0G(c207219sU.A01);
                                                    BT1 bt1 = fgp.A02;
                                                    BTI bti = null;
                                                    if (bt1 != null && (str2 = bt1.A00) != null) {
                                                        FQ2.A00.get(str2);
                                                        FQ3 fq3 = (FQ3) FQ3.A00.get(str2);
                                                        if (fq3 != null) {
                                                            bti = new BTI(fq3, C0RG.A0C);
                                                        }
                                                    }
                                                    String str11 = fgp.A06;
                                                    Integer num2 = (Integer) btp2.A01;
                                                    Integer num3 = C0RG.A01;
                                                    if (num2 == num3) {
                                                        num3 = C0RG.A00;
                                                    }
                                                    C9AG c9ag = new C9AG(a81, a812, viewOnClickListenerC34487GaK, bti, null, null, null, num3, str4, str5, str9, str10, null, null, str11, null, z2, z3);
                                                    CHG chg = MigBottomSheetDialogFragment.A00;
                                                    if (C0A8.A01(c0x0)) {
                                                        SafetyInterventionBottomSheetFragment safetyInterventionBottomSheetFragment = new SafetyInterventionBottomSheetFragment();
                                                        safetyInterventionBottomSheetFragment.A01 = c9ag;
                                                        safetyInterventionBottomSheetFragment.A0x(c0x0, AbstractC93724aA.A00(275));
                                                        c166577qU2.A00(EnumC32507FNb.A01, c186298pl4, c140386hZ.mResultSet.getNullableLong(0, 13), strA16, strA0z, strA10, i5, c140386hZ.mResultSet.getLong(0, 14), c140386hZ.mResultSet.getLong(0, 17));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return C0Es.A00;
                    }
                    if (objA00 instanceof C0AK) {
                        C0AX.A01(objA00);
                    }
                }
                C140216hF c140216hF = (C140216hF) C273418w.A0D(c7rN2.A00);
                C273418w.A0G(c7rN2.A01);
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    AbstractC32954Ffw abstractC32954Ffw2 = (AbstractC32954Ffw) next;
                    if (abstractC32954Ffw2 instanceof FGP) {
                        FGP fgp2 = (FGP) abstractC32954Ffw2;
                        if (fgp2.A08.length() > 0 || fgp2.A07.length() > 0 || fgp2.A01 != null) {
                        }
                    } else if (!(abstractC32954Ffw2 instanceof FGN) && !(abstractC32954Ffw2 instanceof FGO)) {
                        throw C18N.A16();
                    }
                    arrayListA0t3.add(next);
                }
                ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0t3);
                Iterator it2 = arrayListA0t3.iterator();
                while (it2.hasNext()) {
                    arrayListA1S.add(((AbstractC32954Ffw) it2.next()).A01());
                }
                Long lValueOf = Long.valueOf(c186298pl2.A00);
                Long l = (Long) c186298pl2.A01;
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c140216hF, 0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C30259EFm(8, c140216hF, mailboxFutureImplA04, lValueOf, l, arrayListA1S), false);
                C02M.A00(-1593160520);
                this.label = 2;
                C42811uK c42811uKA0w = AbstractC22360AkL.A0w(this);
                ECr.A01(mailboxFutureImplA04, c42811uKA0w, StringTreeSet.OFFSET_BASE_ENCODING);
                c42811uKA0w.BUr(new C36872Heh(mailboxFutureImplA04, 13));
                objA00 = c42811uKA0w.A0F();
                if (objA00 == c0ay) {
                    return c0ay;
                }
                mailboxNullable = (MailboxNullable) objA00;
                if ((mailboxNullable == null ? (C140386hZ) mailboxNullable.value : null) != null) {
                }
                return C0Es.A00;
            } catch (Throwable th2) {
                th = th2;
                i2 = 995605961;
                C02M.A00(i2);
                throw th;
            }
            Map map2 = ((C168707uh) C273418w.A0D(c7rN.A03)).A00;
            map2.remove(c186298pl);
            Iterator it3 = arrayListA0t.iterator();
            while (it3.hasNext()) {
                AbstractC32954Ffw abstractC32954Ffw3 = (AbstractC32954Ffw) it3.next();
                C24750yX.A0G(abstractC32954Ffw3, 1);
                if (!map2.containsKey(c186298pl)) {
                    map2.put(c186298pl, C18N.A10());
                }
                Map map3 = (Map) map2.get(c186298pl);
                if (map3 != null) {
                    map3.put(abstractC32954Ffw3.A01(), abstractC32954Ffw3);
                }
            }
            C273418w.A0G(c7rN.A01);
            ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA0t);
            Iterator it4 = arrayListA0t.iterator();
            while (it4.hasNext()) {
                AbstractC32954Ffw abstractC32954Ffw4 = (AbstractC32954Ffw) it4.next();
                boolean z4 = abstractC32954Ffw4 instanceof FGP;
                BTK btk = z4 ? ((FGP) abstractC32954Ffw4).A00 : abstractC32954Ffw4 instanceof FGN ? ((FGN) abstractC32954Ffw4).A00 : ((FGO) abstractC32954Ffw4).A00;
                AbstractC32584FQi abstractC32584FQiA00 = abstractC32954Ffw4.A00();
                if (!(abstractC32584FQiA00 instanceof FGM)) {
                    throw C18N.A16();
                }
                FGM fgm = (FGM) abstractC32584FQiA00;
                String str12 = fgm.A01;
                String str13 = fgm.A02;
                long j2 = fgm.A00;
                C03R c03rA17 = C18N.A17(AbstractC93724aA.A00(367), abstractC32954Ffw4.A01());
                switch ((z4 ? ((FGP) abstractC32954Ffw4).A05 : abstractC32954Ffw4 instanceof FGN ? ((FGN) abstractC32954Ffw4).A04 : ((FGO) abstractC32954Ffw4).A05).intValue()) {
                    case 1:
                        str = "COMPOSER_BLOCK";
                        break;
                    case 2:
                        str = "ABOVE_COMPOSER_BANNER";
                        break;
                    default:
                        str = "BOTTOM_SHEET";
                        break;
                }
                C03R c03rA172 = C18N.A17("intervention_ui_type", str);
                Integer num4 = null;
                C03R c03rA173 = C18N.A17(AbstractC165597oP.A00(530), btk != null ? (Integer) btk.A00 : null);
                C03R c03rA174 = C18N.A17("max_dismissals", btk != null ? (Integer) btk.A01 : null);
                C03R c03rA175 = C18N.A17(AbstractC93724aA.A00(166), btk != null ? (Integer) btk.A02 : null);
                if (btk != null) {
                    num4 = (Integer) btk.A03;
                }
                arrayListA1S2.add(C05A.A0D(c03rA17, c03rA172, c03rA173, c03rA174, c03rA175, C18N.A17("sync_ttl_ts", num4), C18N.A17(AbstractC93724aA.A00(313), str12), C18N.A17(AbstractC165597oP.A00(724), str13), C18N.A17(AbstractC165597oP.A00(553), Long.valueOf(j2))));
            }
            C140216hF c140216hF2 = (C140216hF) C273418w.A0D(c7rN.A00);
            Long lValueOf2 = Long.valueOf(c186298pl.A00);
            Long l2 = (Long) c186298pl.A01;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c140216hF2.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rARm, new C30259EFm(9, c140216hF2, mailboxFutureImplA042, lValueOf2, l2, arrayListA1S2), false);
            mailboxFutureImplA042.addResultCallback(new EG9(i, 5, arrayListA0t, c7rN, c186298pl));
            C02M.A00(1409226869);
            c7rN2 = this.this$0.A0B;
            c186298pl2 = this.$threadIdentifier;
            C24750yX.A0G(c186298pl2, 1);
            C02M.A05("SafetyInterventionsPersistence.evaluateSafetyInterventionsForThread", 1141035659);
        } catch (Throwable th3) {
            th = th3;
            i2 = -786136116;
        }
        C03R c03r = (C03R) objA00;
        List list2 = (List) c03r.first;
        List list3 = (List) c03r.second;
        arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
        for (Object obj2 : list3) {
            AbstractC32954Ffw abstractC32954Ffw5 = (AbstractC32954Ffw) obj2;
            if ((abstractC32954Ffw5 instanceof FGN ? ((FGN) abstractC32954Ffw5).A03 : abstractC32954Ffw5 instanceof FGP ? ((FGP) abstractC32954Ffw5).A04 : ((FGO) abstractC32954Ffw5).A04) == C0RG.A00) {
                arrayListA0t4.add(obj2);
            }
        }
        arrayListA0t.addAll(arrayListA0t4);
        arrayListA0t.addAll(list2);
        ArrayList arrayListA0t5 = AnonymousClass001.A0t();
        for (Object obj3 : list3) {
            AbstractC32954Ffw abstractC32954Ffw6 = (AbstractC32954Ffw) obj3;
            if ((abstractC32954Ffw6 instanceof FGN ? ((FGN) abstractC32954Ffw6).A03 : abstractC32954Ffw6 instanceof FGP ? ((FGP) abstractC32954Ffw6).A04 : ((FGO) abstractC32954Ffw6).A04) == C0RG.A0C) {
                arrayListA0t5.add(obj3);
            }
        }
        arrayListA0t.addAll(arrayListA0t5);
        c7rN = this.this$0.A0B;
        c186298pl = this.$threadIdentifier;
        i = this.$threadType;
        C24750yX.A0G(c186298pl, 1);
        C02M.A05("SafetyInterventionsPersistence.updateSafetyInterventionsDatabaseAndCache", 824999472);
    }
}
