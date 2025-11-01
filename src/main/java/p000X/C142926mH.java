package p000X;

import android.content.Context;
import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.6mH */
/* loaded from: classes4.dex */
public final class C142926mH {
    public final C34631eO A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final Set A0O;
    public final C1Ae A0P;

    public C142926mH(C1Ae c1Ae) {
        this.A0P = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A03 = C273318u.A03(interfaceC76673fl, 69322);
        this.A07 = C273318u.A03(interfaceC76673fl, 148174);
        this.A05 = C273318u.A03(interfaceC76673fl, 148173);
        this.A0F = C273318u.A03(interfaceC76673fl, 148172);
        this.A0J = C273318u.A03(interfaceC76673fl, 68264);
        this.A00 = new C34631eO(1000L);
        this.A0H = C273318u.A03(interfaceC76673fl, 66084);
        this.A0I = C273318u.A03(interfaceC76673fl, 82078);
        this.A0D = C273318u.A03(interfaceC76673fl, 82789);
        this.A0M = C273318u.A03(interfaceC76673fl, 66966);
        this.A0K = C273318u.A03(interfaceC76673fl, 66965);
        this.A0B = C273318u.A03(interfaceC76673fl, 68063);
        this.A08 = C273318u.A03(interfaceC76673fl, 68060);
        this.A04 = C273318u.A03(interfaceC76673fl, 147477);
        this.A0E = C273318u.A03(interfaceC76673fl, 147478);
        this.A0L = C273318u.A03(interfaceC76673fl, 68061);
        this.A0N = C273318u.A03(interfaceC76673fl, 68062);
        this.A09 = C273318u.A03(interfaceC76673fl, 66061);
        this.A01 = C273518x.A00(67365);
        this.A0C = C273518x.A00(67605);
        this.A06 = C273518x.A00(67782);
        this.A02 = C273518x.A00(67762);
        this.A0A = C273518x.A00(131160);
        this.A0G = C273518x.A00(66948);
        this.A0O = AbstractC061004r.A0G(new C1CQ[]{C1CQ.CAN_REQUEST, C1CQ.OUTGOING_REQUEST, C1CQ.INCOMING_REQUEST});
    }

    private final boolean A00(FbUserSession fbUserSession) {
        C1C7.A03(this.A0P.A00.A00, fbUserSession, 68309);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A09, 36325755352799988L)) {
            this.A0G.A00.get();
            if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341706124697095L)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x0557 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:520:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x064c  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x06e1  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0768  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x07d2  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x080a  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x080c  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x080f  */
    /* JADX WARN: Removed duplicated region for block: B:604:0x0821  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x0825  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x087f  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x0959  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x0a28  */
    /* JADX WARN: Removed duplicated region for block: B:662:0x0a4a  */
    /* JADX WARN: Type inference failed for: r1v123 */
    /* JADX WARN: Type inference failed for: r1v124 */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r1v75, types: [android.content.Context, com.facebook.messaging.model.threads.ThreadSummary] */
    /* JADX WARN: Type inference failed for: r1v85 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImmutableList A01(Context context, C0X0 c0x0, FbUserSession fbUserSession, EnumC168457uG enumC168457uG, ThreadKey threadKey, E81 e81, MigColorScheme migColorScheme, Capabilities capabilities, C4H5 c4h5, HeterogeneousMap heterogeneousMap, EA0 ea0, ImmutableList immutableList, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) throws Resources.NotFoundException {
        boolean z7;
        C141436jZ c141436jZ;
        boolean z8;
        boolean zA1P;
        boolean z9;
        String str3;
        C03R c03r;
        boolean zBooleanValue;
        String str4;
        ThreadSummary threadSummary;
        C03R c03r2;
        boolean z10;
        String str5;
        boolean zBooleanValue2;
        String str6;
        boolean z11;
        C9GJ c9gj;
        C5W0 c5w0;
        Capabilities capabilities2;
        String strValueOf;
        C0M4 c0m4;
        boolean z12;
        boolean zA16;
        AnonymousClass289 anonymousClass289;
        C145906rS c145906rS;
        C146056rl c146056rl;
        boolean zA1H;
        C145906rS c145906rS2;
        C145906rS c145906rS3;
        C145906rS c145906rS4;
        C145906rS c145906rS5;
        boolean z13;
        boolean z14;
        HeterogeneousMap heterogeneousMapA02;
        C5TO c5to;
        int iIntValue;
        C1CQ c1cq;
        C1CQ c1cq2;
        Resources resources;
        int i;
        C6DA c6da;
        C6DA c6da2;
        String str7 = str;
        ImmutableList.Builder builder = ImmutableList.builder();
        C146036rj c146036rj = (C146036rj) heterogeneousMap.A01(C146036rj.A03, C146036rj.A02);
        Integer num = c146036rj.A00;
        Long l = c146036rj.A01;
        if (threadKey.A1F() && !immutableList.isEmpty() && enumC168457uG != EnumC168457uG.A04 && A00(fbUserSession)) {
            C5W0 c5w02 = (C5W0) AbstractC12100Xa.A0U(immutableList);
            UserKey userKey = c5w02.A03;
            boolean z15 = c5w02.A05 == C0RG.A0B;
            Capabilities capabilities3 = c5w02.A04;
            if (capabilities3 != null) {
                boolean z16 = capabilities3.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1) ? false : true;
                HeterogeneousMap heterogeneousMapA022 = c5w02.A02();
                if (heterogeneousMapA022 == null || (c6da2 = (C6DA) heterogeneousMapA022.A00(C6DA.A01)) == null || (c1cq = c6da2.A00) == null) {
                    c1cq = C1CQ.UNKNOWN;
                }
                if (!z15 && z16 && this.A0O.contains(c1cq) && userKey != null) {
                    this.A0G.A00.get();
                    if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341706124828169L)) {
                        C27280Crt c27280Crt = (C27280Crt) this.A0D.A00.get();
                        if (heterogeneousMapA022 == null || (c6da = (C6DA) heterogeneousMapA022.A00(C6DA.A01)) == null || (c1cq2 = c6da.A00) == null) {
                            c1cq2 = C1CQ.UNKNOWN;
                        }
                        String str8 = c5w02.A0A;
                        C24750yX.A0G(userKey, 4);
                        C24750yX.A0G(c1cq2, 5);
                        AbstractC272018e.A05(98444);
                        C187668sJ c187668sJ = new C187668sJ(context, fbUserSession, new GKH(context, c0x0, fbUserSession, C273318u.A00(82533), e81, migColorScheme), c1cq2, userKey);
                        ((C22583Ao2) c27280Crt.A01.A00.get()).A07(C2KN.A0W, C2KO.A1J, c1cq2);
                        DSE dse = new DSE(context, fbUserSession, c27280Crt, threadKey, migColorScheme, c1cq2, c187668sJ, str8);
                        int i2 = AbstractC93944aY.A00;
                        int iOrdinal = c1cq2.ordinal();
                        if (iOrdinal != 5) {
                            resources = c27280Crt.A00.getResources();
                            i = 2132030384;
                            if (iOrdinal != 3) {
                                i = 2132030379;
                            }
                        } else {
                            resources = c27280Crt.A00.getResources();
                            i = 2132030378;
                        }
                        String string = resources.getString(i);
                        C24750yX.A0C(string);
                        C141436jZ c141436jZ2 = new C141436jZ(string);
                        c141436jZ2.A06 = migColorScheme;
                        c141436jZ2.A00 = ((C45761zk) c27280Crt.A02.A00.get()).A05(iOrdinal != 5 ? iOrdinal != 3 ? EnumC34131dQ.A3n : EnumC34131dQ.A3q : EnumC34131dQ.A3i, EnumC45771zl.SIZE_32);
                        c141436jZ2.A08 = "friendship_status_button";
                        c141436jZ2.A04 = dse;
                        c141436jZ2.A09 = z6;
                        builder.add((Object) new C114015Wm(c141436jZ2));
                    }
                }
            }
        }
        if (C5TP.A00(fbUserSession, threadKey, capabilities) && (context instanceof FragmentActivity)) {
            z7 = true;
            C273318u.A06(this.A0P.A00.A00, 147804);
            C41611JkR c41611JkR = new C41611JkR(fbUserSession);
            DSD dsd = new DSD(2, context, fbUserSession, threadKey, migColorScheme, c4h5, c41611JkR);
            int i3 = AbstractC93944aY.A00;
            String string2 = context.getString(2132034158);
            C24750yX.A0C(string2);
            C141436jZ c141436jZ3 = new C141436jZ(string2);
            c141436jZ3.A06 = migColorScheme;
            C4A5 c4a5A03 = C1CO.A03();
            C1DO c1do = C1DO.A0A;
            DSD dsd2 = dsd;
            if (((MobileConfigUnsafeContext) c4a5A03).AcD(c1do, 72342204341887410L)) {
                long jAxU = ((MobileConfigUnsafeContext) C1CO.A03()).AxU(c1do, 72623679318525385L);
                C158987ct c158987ct = new C158987ct();
                c158987ct.A01 = jAxU;
                c158987ct.A03 = dsd;
                c158987ct.A00 = -1L;
                c158987ct.A02 = C273518x.A00(65750);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                dsd2 = c158987ct;
            }
            c141436jZ3.A04 = dsd2;
            c141436jZ3.A02 = new C49332Fj(new C22554AnZ(c41611JkR, 15));
            c141436jZ3.A0B = false;
            C50202Iy c50202Iy = C50202Iy.A01;
            C24750yX.A0C(c50202Iy);
            c141436jZ3.A00 = c50202Iy.A00(C2J0.A0B);
            builder.add((Object) new C114015Wm(c141436jZ3));
        } else {
            z7 = false;
        }
        if (!z4 || !z5) {
            if (z && !z4) {
                C53375QEl c53375QEl = (C53375QEl) this.A07.A00.get();
                threadKey.A0x();
                AEY aey = new AEY(threadKey, ea0, 1);
                int i4 = AbstractC93944aY.A00;
                c141436jZ = new C141436jZ(context.getResources().getString(2132035342));
                c141436jZ.A06 = migColorScheme;
                c141436jZ.A04 = aey;
                c141436jZ.A00 = ((C45761zk) c53375QEl.A00.A00.get()).A05(EnumC34131dQ.A6v, EnumC45771zl.SIZE_32);
            }
            C0M4 c0m42 = this.A0H.A00;
            c0m42.get();
            if (num == null && ((iIntValue = num.intValue()) == 1 || (iIntValue = num.intValue()) == 2 || (iIntValue = num.intValue()) == 3 || (iIntValue = num.intValue()) == 4)) {
                boolean zA1C = threadKey.A1C();
                if (l != null && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342131326525724L)) {
                    long jAxI = ((MobileConfigUnsafeContext) C1CO.A03()).AxI(zA1C ? 72623606303098291L : 72623606303032754L) * 1000;
                    if (jAxI <= 0 || jAxI + l.longValue() >= ((InterfaceC17960lN) this.A0A.A00.get()).now()) {
                    }
                }
                c0m42.get();
                if (iIntValue != 2) {
                    boolean z17 = iIntValue == 3;
                    C0M4 c0m43 = this.A0I.A00;
                    ((C27538Cwu) c0m43.get()).A00 = z17;
                    C27538Cwu c27538Cwu = (C27538Cwu) c0m43.get();
                    this.A0E.A00.get();
                    builder.add((Object) c27538Cwu.A00(fbUserSession, migColorScheme, new C21468ANw(fbUserSession, threadKey, C6S7.A00(immutableList), z17)));
                    threadSummary = 0;
                }
            } else {
                boolean zAc4 = immutableList.size() == 1 ? false : ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326451137502318L);
                z8 = false;
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326451137567855L) && immutableList.size() == 1 && (c5w0 = (C5W0) AbstractC12100Xa.A0V(immutableList)) != null && (capabilities2 = c5w0.A04) != null && capabilities2.A00(110)) {
                    z8 = true;
                }
                zA1P = threadKey.A1P();
                if (!zA1P) {
                    C145786rG c145786rG = (C145786rG) heterogeneousMap.A00(C145786rG.A02);
                    if (c145786rG == null || (c9gj = c145786rG.A00) == null || !c9gj.getBooleanValue(-489267610) || !C18N.A1X(C1CO.A05(fbUserSession), 72343518600767484L)) {
                        z11 = false;
                        c03r = new C03R(Boolean.valueOf(z11), "MARKETPLACE_THREAD");
                    } else {
                        C4IH c4ih = (C4IH) this.A0C.A00.get();
                        Integer numA0S = ThreadKey.A0S(threadKey);
                        C24750yX.A0C(numA0S);
                        boolean zA03 = c4ih.A03(numA0S);
                        z11 = true;
                        if (zA03) {
                        }
                        c03r = new C03R(Boolean.valueOf(z11), "MARKETPLACE_THREAD");
                    }
                } else if (capabilities.A00(25)) {
                    C4IH c4ih2 = (C4IH) this.A0C.A00.get();
                    Integer numA0S2 = ThreadKey.A0S(threadKey);
                    C24750yX.A0C(numA0S2);
                    if (c4ih2.A03(numA0S2)) {
                        c03r = new C03R(false, "READ_ONLY_FEATURE_LIMITED");
                    } else {
                        String strValueOf2 = String.valueOf(threadKey.A0w());
                        C0M4 c0m44 = this.A06.A00;
                        c0m44.get();
                        String strBGD = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36884002317927923L);
                        C24750yX.A0C(strBGD);
                        if (!C24750yX.areEqual(strValueOf2, strBGD) || (C40501pk.A07((C40501pk) c0m44.get()) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052374090882L))) {
                            c0m44.get();
                            String strBGD2 = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36884002317927923L);
                            C24750yX.A0C(strBGD2);
                            if (!C24750yX.areEqual(strValueOf2, strBGD2) && threadKey.A13()) {
                                z9 = false;
                                str3 = "AI_BOT_VOICE_DISABLED";
                            } else if (zAc4) {
                                c03r = new C03R(false, "DEMOTED_CALLER");
                            } else if (z8) {
                                c03r = new C03R(false, "DEMOTED_CALLEE");
                            } else {
                                z9 = true;
                                str3 = null;
                            }
                        } else {
                            z9 = false;
                            str3 = "META_AI_BOT_VOICE_DISABLED";
                        }
                        c03r = new C03R(z9, str3);
                    }
                } else {
                    c03r = new C03R(false, "NO_THREAD_CAPABILITIES");
                }
                zBooleanValue = ((Boolean) c03r.first).booleanValue();
                str4 = (String) c03r.second;
                EnumC78313kS enumC78313kS = EnumC78313kS.A05;
                C03R c03rA17 = C18N.A17("is_shown", String.valueOf(zBooleanValue));
                if (str4 == null) {
                    str4 = "ENABLED";
                }
                Map mapA0y = AbstractC93754aD.A0y("reason", str4, c03rA17);
                threadSummary = 0;
                threadSummary = 0;
                threadSummary = 0;
                AbstractC78323kT.A00(enumC78313kS, null, null, null, mapA0y);
                if (((C34331dm) this.A01.A00.get()).A03(fbUserSession, 37)) {
                    c03r2 = new C03R(false, "NO_CAMERA_CAPABILITY");
                } else if (!capabilities.A00(24)) {
                    c03r2 = new C03R(false, "NO_THREAD_CAPABILITIES");
                } else if (zA1P) {
                    c03r2 = new C03R(false, "MARKETPLACE_THREAD");
                } else {
                    C4IH c4ih3 = (C4IH) this.A0C.A00.get();
                    Integer numA0S3 = ThreadKey.A0S(threadKey);
                    C24750yX.A0C(numA0S3);
                    if (c4ih3.A03(numA0S3)) {
                        c03r2 = new C03R(false, "READ_ONLY_FEATURE_LIMITED");
                    } else {
                        String strValueOf3 = String.valueOf(threadKey.A0w());
                        C0M4 c0m45 = this.A06.A00;
                        c0m45.get();
                        String strBGD3 = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36884002317927923L);
                        C24750yX.A0C(strBGD3);
                        if (C24750yX.areEqual(strValueOf3, strBGD3)) {
                            z10 = false;
                            str5 = "META_AI_BOT_VIDEO_DISABLED";
                        } else {
                            c0m45.get();
                            String strBGD4 = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36884002317927923L);
                            C24750yX.A0C(strBGD4);
                            if (!C24750yX.areEqual(strValueOf3, strBGD4) && threadKey.A13()) {
                                this.A02.A00.get();
                                if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340211484529178L)) {
                                    z10 = false;
                                    str5 = "AI_BOT_VIDEO_DISABLED";
                                }
                            }
                            c03r2 = zAc4 ? new C03R(false, "DEMOTED_CALLER") : z8 ? new C03R(false, "DEMOTED_CALLEE") : new C03R(true, null);
                        }
                        c03r2 = new C03R(z10, str5);
                    }
                }
                zBooleanValue2 = ((Boolean) c03r2.first).booleanValue();
                str6 = (String) c03r2.second;
                EnumC78313kS enumC78313kS2 = EnumC78313kS.A1t;
                C03R c03rA172 = C18N.A17("is_shown", String.valueOf(zBooleanValue2));
                if (str6 == null) {
                    str6 = "ENABLED";
                }
                AbstractC78323kT.A00(enumC78313kS2, null, null, null, AbstractC93754aD.A0y("reason", str6, c03rA172));
                C5TU c5tu = (C5TU) C1C7.A03(this.A0P.A00.A00, fbUserSession, 68219);
                if (zBooleanValue) {
                    if (c5tu.A00()) {
                        C209869yh c209869yh = (C209869yh) this.A09.A00.get();
                        if (str == null) {
                            str7 = "";
                        }
                        C21469ANx c21469ANx = new C21469ANx(fbUserSession, threadKey, c209869yh, migColorScheme, immutableList, str7, zBooleanValue2);
                        builder.add((Object) (zBooleanValue2 ? ((C142906mF) this.A0K.A00.get()).A00(fbUserSession, threadKey, migColorScheme, c21469ANx) : ((C142916mG) this.A0M.A00.get()).A00(EnumC168497uK.CALL_REQUEST_BUTTON, fbUserSession, threadKey, migColorScheme, c21469ANx, false)));
                    }
                    if (!c5tu.A00()) {
                        builder.add((Object) ((C142916mG) this.A0M.A00.get()).A00(EnumC168497uK.CALL_REQUEST_BUTTON, fbUserSession, threadKey, migColorScheme, new C168487uJ(c0x0, fbUserSession, threadKey, (C168477uI) this.A0N.A00.get(), heterogeneousMap, immutableList), false));
                        if (zA1P) {
                            AbstractC78323kT.A00(EnumC78313kS.A19, null, null, null, null);
                        }
                    }
                }
                if (zBooleanValue2 && !c5tu.A00()) {
                    builder.add((Object) ((C142906mF) this.A0K.A00.get()).A00(fbUserSession, threadKey, migColorScheme, new C187668sJ(fbUserSession, threadKey, (C168507uL) this.A0L.A00.get(), immutableList)));
                }
            }
            strValueOf = String.valueOf(threadKey.A0x());
            c0m4 = this.A02.A00;
            if (!((C34781ei) c0m4.get()).A1T(strValueOf)) {
                z12 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343986752203038L);
            }
            zA16 = threadKey.A16();
            if (!zA16 && capabilities.A00(242) && !C24750yX.areEqual(str2, EnumC28021Bz.A09.toString()) && ((C34781ei) c0m4.get()).A18(fbUserSession) && !z && !z5) {
                C5W0 c5w03 = (C5W0) AbstractC12100Xa.A0V(immutableList);
                Long l2 = (c5w03 == null || (heterogeneousMapA02 = c5w03.A02()) == null || (c5to = (C5TO) heterogeneousMapA02.A00(C5TO.A0D)) == null) ? threadSummary : c5to.A04;
                C34781ei.A02((C34781ei) c0m4.get());
                if (C34801ek.A00(fbUserSession) && C24750yX.areEqual(strValueOf, C18M.A00(17))) {
                    z13 = true;
                    if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340211476664804L)) {
                    }
                    C34781ei.A02((C34781ei) c0m4.get());
                    if (C34801ek.A00(fbUserSession)) {
                        z14 = false;
                        if (!z13) {
                        }
                        if (!z12) {
                        }
                    }
                } else {
                    z13 = false;
                    C34781ei.A02((C34781ei) c0m4.get());
                    if (C34801ek.A00(fbUserSession) || C24750yX.areEqual(strValueOf, C18M.A00(17))) {
                        z14 = false;
                        if (!z13 || z14) {
                            if (!z12) {
                                C207859tg c207859tg = (C207859tg) this.A03.A00.get();
                                String string3 = l2 != null ? l2.toString() : threadSummary;
                                this.A04.A00.get();
                                AnonymousClass923 anonymousClass923 = new AnonymousClass923(c0x0, 0);
                                C0M4 c0m46 = c207859tg.A01.A00;
                                C2ON c2on = ((C34781ei) c0m46.get()).A1T(strValueOf) ? C2ON.A0j : C2ON.A0s;
                                C34781ei.A02((C34781ei) c0m46.get());
                                EnumC34131dQ enumC34131dQ = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340211487478320L) ? EnumC34131dQ.A2D : EnumC34131dQ.A46;
                                int i5 = AbstractC93944aY.A00;
                                String string4 = c207859tg.A00.getResources().getString(2132034747);
                                C24750yX.A0C(string4);
                                C141436jZ c141436jZ4 = new C141436jZ(string4);
                                c141436jZ4.A06 = migColorScheme;
                                c141436jZ4.A04 = new C21245AEa(c2on, c207859tg, capabilities, anonymousClass923, string3, strValueOf);
                                c141436jZ4.A02 = new C49332Fj(new C21748AZj(context, fbUserSession, c2on, c207859tg, capabilities, string3, 2));
                                c141436jZ4.A00 = ((C45761zk) c207859tg.A04.A00.get()).A05(enumC34131dQ, EnumC45771zl.SIZE_32);
                                builder.add((Object) new C114015Wm(c141436jZ4));
                            }
                        }
                    } else {
                        z14 = true;
                        if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340211476599267L)) {
                        }
                        if (!z13) {
                        }
                        if (!z12) {
                        }
                    }
                }
            } else if (z12 && !z) {
                C53373QEj c53373QEj = (C53373QEj) this.A0F.A00.get();
                int i6 = AbstractC93944aY.A00;
                C141436jZ c141436jZ5 = new C141436jZ(context.getString(2132018505));
                c141436jZ5.A06 = migColorScheme;
                c141436jZ5.A04 = new AEX(ea0, strValueOf);
                c141436jZ5.A00 = ((C45761zk) c53373QEj.A00.A00.get()).A05(EnumC34131dQ.A7J, EnumC45771zl.SIZE_32);
                builder.add((Object) new C114015Wm(c141436jZ5));
            }
            anonymousClass289 = C145906rS.A02;
            c145906rS = (C145906rS) heterogeneousMap.A00(anonymousClass289);
            if (c145906rS != null && c145906rS.A01) {
                c145906rS5 = (C145906rS) heterogeneousMap.A00(anonymousClass289);
                if ((c145906rS5 == null ? c145906rS5.A00 : threadSummary) != EnumC182658ij.A02 || capabilities.A00(223)) {
                    builder.add((Object) AbstractC27701D0l.A00(context, fbUserSession, threadKey, threadSummary, migColorScheme));
                }
            }
            C146046rk c146046rk = (C146046rk) this.A08.A00.get();
            if (capabilities.A00(188)) {
                C8AU c8au = (C8AU) C1C7.A02(threadSummary, fbUserSession, 67360);
                long j = threadKey.A02;
                AbstractC202289ih.A00((InterfaceC12540aG) c8au.A02.A00.get(), AbstractC165597oP.A00(650), "impression", AbstractC22351AkC.A00(130), j);
                A0N.A00((A0N) c146046rk.A00.A00.get(), "entrypoint_impression", j);
                int iA05 = ((C45761zk) c146046rk.A01.A00.get()).A05(EnumC34131dQ.A6r, EnumC45771zl.SIZE_32);
                String string5 = context.getResources().getString(2132019603);
                C24750yX.A0C(string5);
                HXU.A00(context);
                int i7 = AbstractC93944aY.A00;
                C141436jZ c141436jZ6 = new C141436jZ(string5);
                c141436jZ6.A06 = migColorScheme;
                c141436jZ6.A00 = iA05;
                c141436jZ6.A08 = "thread_view_title_bar_bmop_product_button";
                c141436jZ6.A04 = new C21248AEd(4, c8au, threadKey, context, c146046rk);
                builder.add((Object) new C114015Wm(c141436jZ6));
            }
            c146056rl = (C146056rl) heterogeneousMap.A00(C146056rl.A05);
            if (c146056rl != null) {
                ThreadKey threadKeyA09 = ThreadKey.A09(c146056rl.A00);
                Long l3 = c146056rl.A02;
                if (l3 != null) {
                    long jLongValue = l3.longValue();
                    C0M4 c0m47 = this.A0B.A00;
                    c0m47.get();
                    boolean z18 = c146056rl.A04;
                    boolean z19 = c146056rl.A03;
                    if (threadKey.A17() && C1289065j.A01(Long.valueOf(threadKeyA09.A0w()), jLongValue) && !z18 && !z19) {
                        builder.add((Object) ((C181968hL) c0m47.get()).A00(context, fbUserSession, threadKey, threadKeyA09, migColorScheme, jLongValue));
                    }
                }
            }
            zA1H = threadKey.A1H();
            boolean z20 = !threadKey.A1J() && (c145906rS3 = (C145906rS) heterogeneousMap.A00(anonymousClass289)) != null && c145906rS3.A01 && ((c145906rS4 = (C145906rS) heterogeneousMap.A00(anonymousClass289)) == null || c145906rS4.A00 == null);
            if ((zA1H || z20) && capabilities.A00(19)) {
                builder.add((Object) C7BU.A00(context, fbUserSession, threadKey, migColorScheme, ea0, heterogeneousMap.A00(GnT.A01) != null));
            }
            if (capabilities.A00(23) && ((zA16 || threadKey.A17() || !A00(fbUserSession)) && !z7 && !((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342204342346163L) && !z12)) {
                C141416jX c141416jX = new C141416jX((C141396jV) C1Y5.A00("com_facebook_messaging_threadsettings_plugins_interfaces_threadviewentrypoint_longpresshandler_ThreadSettingsButtonLongPressHandlerSpec", "All", new Object[]{fbUserSession, threadKey}));
                builder.add((Object) ((C141426jY) this.A0J.A00.get()).A00(new AEY(this, ea0, 2), !c141416jX.A01() ? new C28948DjO(new C187458rp(c141416jX, 12)) : threadSummary, migColorScheme));
            }
            c145906rS2 = (C145906rS) heterogeneousMap.A00(anonymousClass289);
            if (c145906rS2 != null && !c145906rS2.A01) {
                builder.add((Object) GFI.A00(context, c0x0, fbUserSession, threadKey, threadSummary, migColorScheme));
            }
            ImmutableList immutableListBuild = builder.build();
            C24750yX.A0C(immutableListBuild);
            return immutableListBuild;
        }
        C53374QEk c53374QEk = (C53374QEk) this.A05.A00.get();
        threadKey.A0x();
        AEY aey2 = new AEY(threadKey, ea0, 0);
        int i8 = AbstractC93944aY.A00;
        c141436jZ = new C141436jZ(context.getResources().getString(2132018769));
        c141436jZ.A06 = migColorScheme;
        c141436jZ.A04 = aey2;
        c141436jZ.A00 = ((C45761zk) c53374QEk.A00.A00.get()).A05((!z3 || z2) ? EnumC34131dQ.A0o : EnumC34131dQ.A0p, EnumC45771zl.SIZE_32);
        c141436jZ.A09 = z3;
        builder.add((Object) new C114015Wm(c141436jZ));
        C0M4 c0m422 = this.A0H.A00;
        c0m422.get();
        if (num == null) {
            if (immutableList.size() == 1) {
            }
            z8 = false;
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326451137567855L)) {
                z8 = true;
            }
            zA1P = threadKey.A1P();
            if (!zA1P) {
            }
            zBooleanValue = ((Boolean) c03r.first).booleanValue();
            str4 = (String) c03r.second;
            EnumC78313kS enumC78313kS3 = EnumC78313kS.A05;
            C03R c03rA173 = C18N.A17("is_shown", String.valueOf(zBooleanValue));
            if (str4 == null) {
            }
            Map mapA0y2 = AbstractC93754aD.A0y("reason", str4, c03rA173);
            threadSummary = 0;
            threadSummary = 0;
            threadSummary = 0;
            AbstractC78323kT.A00(enumC78313kS3, null, null, null, mapA0y2);
            if (((C34331dm) this.A01.A00.get()).A03(fbUserSession, 37)) {
            }
            zBooleanValue2 = ((Boolean) c03r2.first).booleanValue();
            str6 = (String) c03r2.second;
            EnumC78313kS enumC78313kS22 = EnumC78313kS.A1t;
            C03R c03rA1722 = C18N.A17("is_shown", String.valueOf(zBooleanValue2));
            if (str6 == null) {
            }
            AbstractC78323kT.A00(enumC78313kS22, null, null, null, AbstractC93754aD.A0y("reason", str6, c03rA1722));
            C5TU c5tu2 = (C5TU) C1C7.A03(this.A0P.A00.A00, fbUserSession, 68219);
            if (zBooleanValue) {
            }
            if (zBooleanValue2) {
                builder.add((Object) ((C142906mF) this.A0K.A00.get()).A00(fbUserSession, threadKey, migColorScheme, new C187668sJ(fbUserSession, threadKey, (C168507uL) this.A0L.A00.get(), immutableList)));
            }
        }
        strValueOf = String.valueOf(threadKey.A0x());
        c0m4 = this.A02.A00;
        if (!((C34781ei) c0m4.get()).A1T(strValueOf)) {
        }
        zA16 = threadKey.A16();
        if (!zA16) {
            if (z12) {
                C53373QEj c53373QEj2 = (C53373QEj) this.A0F.A00.get();
                int i62 = AbstractC93944aY.A00;
                C141436jZ c141436jZ52 = new C141436jZ(context.getString(2132018505));
                c141436jZ52.A06 = migColorScheme;
                c141436jZ52.A04 = new AEX(ea0, strValueOf);
                c141436jZ52.A00 = ((C45761zk) c53373QEj2.A00.A00.get()).A05(EnumC34131dQ.A7J, EnumC45771zl.SIZE_32);
                builder.add((Object) new C114015Wm(c141436jZ52));
            }
        }
        anonymousClass289 = C145906rS.A02;
        c145906rS = (C145906rS) heterogeneousMap.A00(anonymousClass289);
        if (c145906rS != null) {
            c145906rS5 = (C145906rS) heterogeneousMap.A00(anonymousClass289);
            if ((c145906rS5 == null ? c145906rS5.A00 : threadSummary) != EnumC182658ij.A02) {
                builder.add((Object) AbstractC27701D0l.A00(context, fbUserSession, threadKey, threadSummary, migColorScheme));
            }
        }
        C146046rk c146046rk2 = (C146046rk) this.A08.A00.get();
        if (capabilities.A00(188)) {
        }
        c146056rl = (C146056rl) heterogeneousMap.A00(C146056rl.A05);
        if (c146056rl != null) {
        }
        zA1H = threadKey.A1H();
        if (threadKey.A1J()) {
        }
        if (zA1H) {
            builder.add((Object) C7BU.A00(context, fbUserSession, threadKey, migColorScheme, ea0, heterogeneousMap.A00(GnT.A01) != null));
        } else {
            builder.add((Object) C7BU.A00(context, fbUserSession, threadKey, migColorScheme, ea0, heterogeneousMap.A00(GnT.A01) != null));
        }
        if (capabilities.A00(23)) {
            C141416jX c141416jX2 = new C141416jX((C141396jV) C1Y5.A00("com_facebook_messaging_threadsettings_plugins_interfaces_threadviewentrypoint_longpresshandler_ThreadSettingsButtonLongPressHandlerSpec", "All", new Object[]{fbUserSession, threadKey}));
            builder.add((Object) ((C141426jY) this.A0J.A00.get()).A00(new AEY(this, ea0, 2), !c141416jX2.A01() ? new C28948DjO(new C187458rp(c141416jX2, 12)) : threadSummary, migColorScheme));
        }
        c145906rS2 = (C145906rS) heterogeneousMap.A00(anonymousClass289);
        if (c145906rS2 != null) {
            builder.add((Object) GFI.A00(context, c0x0, fbUserSession, threadKey, threadSummary, migColorScheme));
        }
        ImmutableList immutableListBuild2 = builder.build();
        C24750yX.A0C(immutableListBuild2);
        return immutableListBuild2;
    }
}
