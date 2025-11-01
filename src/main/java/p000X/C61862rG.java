package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.dextricks.DexStore;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.mqtt.service.ConnectionConfig;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableList;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.2rG */
/* loaded from: classes2.dex */
public final class C61862rG extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f118$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61862rG(int i, Object obj, Object obj2) {
        super(0);
        this.f118$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:304:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x02dc  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        String str;
        final C1T0 c1t0;
        int i;
        InterfaceC63682uU interfaceC63682uUBJ6;
        boolean zA0H;
        C28465DbG c28465DbG;
        boolean z;
        C2YB c2yb;
        switch (this.f118$t) {
            case 0:
                C22E.A01((C22E) this.A01, "OMNISTORE", false, true, true, true, true).A04(new C27991DHn(this.A00, 1));
                return C0Es.A00;
            case 1:
                AnonymousClass194 anonymousClass194 = (AnonymousClass194) this.A01;
                return C3D9.A00((ViewerContext) this.A00, !C24750yX.areEqual(anonymousClass194.A0H.A02, ViewerContext.A01) ? anonymousClass194.A0H.A02 : (ViewerContext) this.A00);
            case 2:
                ((C48602Cc) this.A01).A04 = (InterfaceC90384Js) this.A00;
                return C0Es.A00;
            case 3:
                ((C48602Cc) this.A01).A07 = (C48612Cd) this.A00;
                return C0Es.A00;
            case 4:
                ((C48602Cc) this.A01).A06 = (C47Q) this.A00;
                return C0Es.A00;
            case 5:
                ((C48602Cc) this.A01).A05 = (InterfaceC90384Js) this.A00;
                return C0Es.A00;
            case 6:
                C20F c20f = ((C479229a) this.A01).A06.A0D;
                return new C2JO(new C36442HSy(c20f != null ? AbstractC42681u7.A02(null, null, new C22390Akq(null, (Function2) this.A00), C2OA.A00(c20f), 3) : null, 4));
            case 7:
                return AbstractC42831uN.A02(((InterfaceC09530Lf) this.A01).plus((InterfaceC09530Lf) this.A00));
            case 8:
                Context context = ((C479229a) this.A00).A06.A0C;
                C24750yX.A0C(C50202Iy.A01);
                C24750yX.A0G(((C2Ng) this.A01).A03, 0);
                return context.getDrawable(C2J1.A00(C2J0.A0B));
            case 9:
                return !C18N.A1X(C1CO.A0A(this.A00), 36323964353729579L) ? EnumC25905CJd.A02 : C18N.A1X(C1CO.A08(), 36323964354384946L) ? EnumC25905CJd.A04 : EnumC25905CJd.A03;
            case 10:
                c1t0 = (C1T0) this.A01;
                C1T0.A00(c1t0).markerPoint(729359070, AbstractC10760Rg.A0i("connection_", "_end", c1t0.A00));
                C1T0.A02(c1t0, (short) 2);
                return C0Es.A00;
            case 11:
                c1t0 = (C1T0) this.A01;
                if (!c1t0.A01) {
                    final FbUserSession fbUserSession = (FbUserSession) this.A00;
                    C06V.A00().A00(new InterfaceC09490Kz() { // from class: X.3Tf
                        @Override // p000X.InterfaceC09490Kz
                        public void CG9(String str2) {
                            C24750yX.A0G(str2, 0);
                            C1T0 c1t02 = c1t0;
                            C1T0.A01(c1t02, new C22939AuB(c1t02, "connect_failed", str2, 2));
                        }

                        @Override // p000X.InterfaceC09490Kz
                        public void CGA(String str2) {
                            C24750yX.A0G(str2, 0);
                            C1T0 c1t02 = c1t0;
                            C1T0.A01(c1t02, new C63792un(fbUserSession, c1t02, str2));
                        }

                        @Override // p000X.InterfaceC09490Kz
                        public void CGB() {
                            C1T0 c1t02 = c1t0;
                            C1T0.A01(c1t02, new C61862rG(10, fbUserSession, c1t02));
                        }

                        @Override // p000X.InterfaceC09490Kz
                        public void CGC(String str2) {
                            C24750yX.A0G(str2, 0);
                            C1T0 c1t02 = c1t0;
                            C1T0.A01(c1t02, new C22939AuB(c1t02, str2, (String) null, 2));
                        }

                        @Override // p000X.InterfaceC09490Kz
                        public void D1V(String str2) {
                            C24750yX.A0G(str2, 0);
                            C1T0 c1t02 = c1t0;
                            C1T0.A01(c1t02, new C22410AlA(str2, c1t02, 9));
                        }

                        @Override // p000X.InterfaceC09490Kz
                        public void D1W(int i2, String str2) {
                        }
                    });
                    c1t0.A01 = true;
                }
                c1t0.A00 = 0;
                C1T0.A00(c1t0).markerStart(729359070, false);
                C1T0.A00(c1t0).markerPoint(729359070, "msys_bootstrap_start");
                C1T0.A00(c1t0).markerPoint(729359070, "slimsys_start");
                C1T0.A00(c1t0).markerAnnotate(729359070, "instrumentation_version", "2");
                if (((C27U) C273418w.A0D(c1t0.A02)).A03()) {
                    C1T0.A00(c1t0).markerAnnotate(729359070, "already_connected", true);
                    C1T0.A02(c1t0, (short) 2);
                }
                return C0Es.A00;
            case 12:
                C1T1 c1t1 = (C1T1) this.A01;
                C1T2 c1t2 = c1t1.A01;
                c1t2.A04 = ((C0Js) c1t1.A0B.A00.get()).now();
                if (C1T1.A05(c1t1, 1)) {
                    C1T1.A00(c1t1).markerPoint(729351308, 1, "sync_completed");
                    C1T1.A01(c1t2, c1t1, 1);
                }
                if (C1T1.A05(c1t1, 2)) {
                    C1T1.A00(c1t1).markerPoint(729351308, 2, "other_sync_completed");
                }
                return C0Es.A00;
            case 13:
                C113045Rr c113045Rr = (C113045Rr) ((C273418w) this.A00).A00.get();
                ThreadKey threadKey = (ThreadKey) this.A01;
                return c113045Rr.A00(AbstractC84463wF.A01(), threadKey.A15() ? 4096 : 0, threadKey.A0x());
            case 14:
                List<EnumC35341fo> list = (List) this.A00;
                C35561gC c35561gC = (C35561gC) this.A01;
                ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(list, 10));
                for (EnumC35341fo enumC35341fo : list) {
                    C24750yX.A0G(enumC35341fo, 0);
                    String str2 = AbstractC35361fq.A00(enumC35341fo).itemListProcessorRegistry;
                    if (str2 == null) {
                        throw AnonymousClass001.A0M(" does not yet support this plugin interface.", C18P.A0q(enumC35341fo));
                    }
                    arrayList.add(new C478828v((C478628s) C1Y5.A00("com_facebook_messaging_inbox_plugins_interfaces_itemlistprocessor_ItemListProcessorInterfaceSpec", str2, new Object[]{c35561gC.A01, c35561gC.A02})));
                }
                return arrayList;
            case 15:
                AbstractC272018e.A08(null, ((C1Ae) this.A00).A00.A00, 68093);
                C40271pN c40271pN = (C40271pN) this.A01;
                return new C470825f(c40271pN.A03, c40271pN.A02);
            case 16:
                return new AnonymousClass499((FbUserSession) this.A01, (Context) this.A00) { // from class: X.2Ur
                    public final FbUserSession A00;
                    public final C273418w A01;
                    public final C273418w A02;
                    public final Context A03;
                    public final AnonymousClass289 A04;

                    public C2Ur(FbUserSession fbUserSession2, Context context2) {
                        C24750yX.A0G(context2, 1);
                        C24750yX.A0G(fbUserSession2, 2);
                        this.A03 = context2;
                        this.A00 = fbUserSession2;
                        this.A02 = AbstractC29061Hl.A02(fbUserSession2, 16787);
                        this.A01 = C273518x.A00(67706);
                        this.A04 = C52512Us.A02;
                    }

                    @Override // p000X.AnonymousClass499
                    public AnonymousClass289 Auy() {
                        return this.A04;
                    }

                    @Override // p000X.AnonymousClass499
                    public /* bridge */ /* synthetic */ C4BY B07(ThreadSummary threadSummary) throws NumberFormatException {
                        List listUnmodifiableList;
                        ArrayList arrayList2;
                        C24750yX.A0G(threadSummary, 0);
                        C0M4 c0m4 = this.A02.A00;
                        if (!((C51412Ph) c0m4.get()).A02(threadSummary)) {
                            return null;
                        }
                        C51412Ph c51412Ph = (C51412Ph) c0m4.get();
                        C54512br c54512br = (C54512br) c51412Ph.A01.get();
                        String str3 = threadSummary.A1i;
                        if (str3 != null && str3.length() != 0) {
                            return null;
                        }
                        ImmutableList immutableList = threadSummary.A1B;
                        if (immutableList.size() > c54512br.A00 || C2P5.A0G(threadSummary)) {
                            return null;
                        }
                        ImmutableList immutableListA01 = c51412Ph.A01(threadSummary);
                        if (immutableListA01 == null || immutableListA01.isEmpty()) {
                            C4GG it = immutableList.iterator();
                            while (it.hasNext()) {
                                ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
                                if (threadParticipant.A03 >= threadSummary.A0N) {
                                    UserKey userKey = threadParticipant.A05.A0G;
                                    C24750yX.A0B(userKey);
                                    if (!userKey.equals(c51412Ph.A00.get())) {
                                    }
                                }
                            }
                            return null;
                        }
                        this.A01.A00.get();
                        C51412Ph c51412Ph2 = (C51412Ph) c0m4.get();
                        C54702cC c54702cC = new C54702cC(new Predicate() { // from class: X.2cB
                            public final /* synthetic */ ThreadSummary A00;
                            public final /* synthetic */ C51412Ph A01;

                            public /* synthetic */ C54692cB(ThreadSummary threadSummary2, C51412Ph c51412Ph22) {
                                c51412Ph = c51412Ph22;
                                threadSummary = threadSummary2;
                            }

                            @Override // com.google.common.base.Predicate
                            public final boolean apply(Object obj) {
                                C51412Ph c51412Ph3 = c51412Ph;
                                ThreadSummary threadSummary2 = threadSummary;
                                ThreadParticipant threadParticipant2 = (ThreadParticipant) obj;
                                if (threadParticipant2 == null || threadParticipant2.A03 < threadSummary2.A0N) {
                                    return false;
                                }
                                UserKey userKey2 = threadParticipant2.A05.A0G;
                                C24750yX.A0B(userKey2);
                                return !userKey2.equals(c51412Ph3.A00.get());
                            }
                        }, immutableList);
                        if (c54702cC.iterator().hasNext()) {
                            AbstractC40221pF abstractC40221pF = c51412Ph22.A02;
                            Iterator it2 = c54702cC.iterator();
                            if (it2.hasNext()) {
                                Object[] objArr = new Object[6];
                                int i2 = 0;
                                Object obj = null;
                                while (it2.hasNext()) {
                                    Object next = it2.next();
                                    int i3 = i2;
                                    if (i2 == 0) {
                                        objArr[0] = next;
                                        obj = next;
                                        i2 = 1;
                                    } else if (i2 < 3) {
                                        i2++;
                                        objArr[i3] = next;
                                        if (abstractC40221pF.compare(next, obj) > 0) {
                                            obj = next;
                                        }
                                    } else if (abstractC40221pF.compare(next, obj) < 0) {
                                        i2++;
                                        objArr[i3] = next;
                                        if (i2 == 6) {
                                            int i4 = 5;
                                            int iA01 = AbstractC29171Hy.A01(RoundingMode.CEILING, 5) * 3;
                                            int iMax = 0;
                                            int i5 = 0;
                                            int i6 = 0;
                                            while (true) {
                                                int i7 = ((iMax + i4) + 1) >>> 1;
                                                Object obj2 = objArr[i7];
                                                objArr[i7] = objArr[i4];
                                                int i8 = iMax;
                                                for (int i9 = iMax; i9 < i4; i9++) {
                                                    if (abstractC40221pF.compare(objArr[i9], obj2) < 0) {
                                                        Object obj3 = objArr[i8];
                                                        objArr[i8] = objArr[i9];
                                                        objArr[i9] = obj3;
                                                        i8++;
                                                    }
                                                }
                                                objArr[i4] = objArr[i8];
                                                objArr[i8] = obj2;
                                                if (i8 <= 3) {
                                                    if (i8 >= 3) {
                                                        break;
                                                    }
                                                    iMax = Math.max(i8, iMax + 1);
                                                    i6 = i8;
                                                } else {
                                                    i4 = i8 - 1;
                                                }
                                                i5++;
                                                if (i5 >= iA01) {
                                                    Arrays.sort(objArr, iMax, i4 + 1, abstractC40221pF);
                                                    break;
                                                }
                                                if (iMax >= i4) {
                                                    break;
                                                }
                                            }
                                            i2 = 3;
                                            obj = objArr[i6];
                                            while (true) {
                                                i6++;
                                                if (i6 < 3) {
                                                    if (abstractC40221pF.compare(objArr[i6], obj) > 0) {
                                                        obj = objArr[i6];
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                Arrays.sort(objArr, 0, i2, abstractC40221pF);
                                if (i2 > 3) {
                                    Arrays.fill(objArr, 3, 6, (Object) null);
                                    i2 = 3;
                                }
                                listUnmodifiableList = Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(objArr, i2)));
                            } else {
                                listUnmodifiableList = Collections.emptyList();
                            }
                            arrayList2 = new ArrayList(listUnmodifiableList.size());
                            Iterator it3 = listUnmodifiableList.iterator();
                            while (it3.hasNext()) {
                                arrayList2.add(C2NN.A00((ThreadParticipant) it3.next()));
                            }
                        } else {
                            arrayList2 = new ArrayList();
                        }
                        List listA01 = ((C51412Ph) c0m4.get()).A01(threadSummary2);
                        if (listA01 != null && listA01.size() > 3) {
                            listA01 = listA01.subList(0, 3);
                        }
                        return new C52512Us(arrayList2, listA01);
                    }
                };
            case 17:
                return new AnonymousClass499((FbUserSession) this.A01) { // from class: X.2Ut
                    public final C273418w A00;
                    public final C273418w A01;
                    public final AnonymousClass289 A02;

                    public C2Ut(FbUserSession fbUserSession2) {
                        C24750yX.A0G(fbUserSession2, 2);
                        this.A00 = AbstractC29061Hl.A02(fbUserSession2, 68258);
                        this.A01 = AbstractC29061Hl.A02(fbUserSession2, 16787);
                        this.A02 = C2Uu.A01;
                    }

                    @Override // p000X.AnonymousClass499
                    public AnonymousClass289 Auy() {
                        return this.A02;
                    }

                    @Override // p000X.AnonymousClass499
                    public /* bridge */ /* synthetic */ C4BY B07(ThreadSummary threadSummary) {
                        C2ZY c2zy;
                        C24750yX.A0G(threadSummary, 0);
                        if (!((C51412Ph) this.A01.A00.get()).A02(threadSummary)) {
                            return null;
                        }
                        int iIntValue = ((C2U2) this.A00.A00.get()).A00(threadSummary).intValue();
                        if (iIntValue == 2) {
                            c2zy = C2ZY.A02;
                        } else if (iIntValue == 4) {
                            c2zy = C2ZY.A03;
                        } else if (iIntValue == 3) {
                            c2zy = C2ZY.A06;
                        } else if (iIntValue == 0) {
                            c2zy = C2ZY.A07;
                        } else {
                            if (iIntValue != 1) {
                                throw C18N.A16();
                            }
                            c2zy = C2ZY.A08;
                        }
                        return new C2Uu(c2zy);
                    }
                };
            case 18:
                final boolean z2 = true;
                if (C2Y4.A01((C2Y4) this.A01) && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343273787696930L)) {
                    final int iB7L = ((MigColorScheme) this.A00).B7L();
                    final float f = 12.0f;
                    c2yb = new C2YB(iB7L, f, z2) { // from class: X.3jA
                        public final float A00;
                        public final int A01;
                        public final boolean A02;

                        {
                            this.A01 = iB7L;
                            this.A00 = f;
                            this.A02 = z2;
                        }

                        @Override // p000X.C2YB
                        public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
                            C1GB c78973ll;
                            C3d3 c3d3 = (C3d3) obj;
                            C24750yX.A0G(c41681s6, 0);
                            C24750yX.A0G(c3d3, 1);
                            C02M.A05("UnreadBadgeRenderer.render", -705809258);
                            try {
                                if (((C52992Xz) c3d3).A04) {
                                    c78973ll = new C78973ll(this.A01, 8.0f, this.A00);
                                } else if (this.A02) {
                                    AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                                    anonymousClass273A01.A1o(C28u.CENTER);
                                    anonymousClass273A01.A0p(this.A00);
                                    anonymousClass273A01.A0Z(0.0f);
                                    c78973ll = anonymousClass273A01.A00;
                                } else {
                                    c78973ll = null;
                                }
                                C02M.A00(-754003621);
                                return c78973ll;
                            } catch (Throwable th) {
                                C02M.A00(2110341212);
                                throw th;
                            }
                        }
                    };
                } else {
                    c2yb = null;
                }
                return new C2YB(null, c2yb) { // from class: X.2YC
                    public final InterfaceC22037AeZ A00;
                    public final C2YB[] A01;

                    public C2YC(InterfaceC22037AeZ interfaceC22037AeZ, C2YB... c2ybArr) {
                        this.A00 = interfaceC22037AeZ;
                        this.A01 = c2ybArr;
                    }

                    @Override // p000X.C2YB
                    public C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
                        Integer numValueOf;
                        C1GB c1gbCpm;
                        C24750yX.A0G(c41681s6, 0);
                        C2YB[] c2ybArr = this.A01;
                        ArrayList arrayList2 = new ArrayList();
                        int length = c2ybArr.length;
                        int i2 = 0;
                        int i3 = 0;
                        while (true) {
                            numValueOf = null;
                            if (i3 >= length) {
                                break;
                            }
                            C2YB c2yb2 = c2ybArr[i3];
                            if (c2yb2 != null && (c1gbCpm = c2yb2.Cpm(c41681s6, obj, obj2)) != null) {
                                arrayList2.add(c1gbCpm);
                            }
                            i3++;
                        }
                        if (arrayList2.isEmpty()) {
                            return null;
                        }
                        InterfaceC22037AeZ interfaceC22037AeZ = this.A00;
                        if (interfaceC22037AeZ != null) {
                            Resources resources = c41681s6.A0C.getResources();
                            C24750yX.A0C(resources);
                            numValueOf = Integer.valueOf(interfaceC22037AeZ.Cs9(resources));
                        }
                        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                        anonymousClass273A01.A2R(C28u.CENTER);
                        for (Object obj3 : arrayList2) {
                            int i4 = i2 + 1;
                            if (i2 < 0) {
                                AbstractC16250gj.A1L();
                                throw C0RU.createAndThrow();
                            }
                            C1GB c1gb = (C1GB) obj3;
                            if (numValueOf == null || i2 == 0) {
                                anonymousClass273A01.A2P(c1gb);
                            } else {
                                C2GO c2goA00 = C2GL.A00(c41681s6);
                                c2goA00.A2P(c1gb);
                                c2goA00.A1y(AnonymousClass277.START, numValueOf.intValue());
                                anonymousClass273A01.A2O(c2goA00);
                            }
                            i2 = i4;
                        }
                        return anonymousClass273A01.A00;
                    }
                };
            case 19:
                C2ZJ c2zj = new C2ZJ(EnumC45451zD.A04.A00());
                C2Y4 c2y4 = (C2Y4) this.A01;
                FbUserSession fbUserSession2 = c2y4.A00;
                AbstractC33121bL.A0E();
                C2YB c2yb2 = null;
                C2ZS c2zs = !AbstractC53232Yy.A00() ? new C2YB(new C2ZR(EnumC34141dR.A2t), (C4AE) c2y4.A05.getValue(), ((MigColorScheme) this.A00).BCP()) { // from class: X.2ZS
                    public final int A00;
                    public final C4F8 A01;
                    public final C4AE A02;

                    public C2ZS(C4F8 c4f8, C4AE c4ae, int i2) {
                        C24750yX.A0G(c4ae, 1);
                        this.A02 = c4ae;
                        this.A01 = c4f8;
                        this.A00 = i2;
                    }

                    @Override // p000X.C2YB
                    public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
                        C3d3 c3d3 = (C3d3) obj;
                        C24750yX.A0G(c41681s6, 0);
                        C24750yX.A0G(c3d3, 1);
                        Context context2 = c41681s6.A0C;
                        C24750yX.A0C(context2);
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context2, null, 65552);
                        FbUserSession fbUserSession3 = C19p.A07;
                        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                        if (((C52992Xz) c3d3).A01.A00(C52502Uq.A00) == null) {
                            return null;
                        }
                        final Drawable drawableCsA = this.A02.CsA(fbUserSessionA06, this.A01);
                        final int i2 = this.A00;
                        return new C1H4(drawableCsA, fbUserSessionA06, i2) { // from class: X.3i7
                            public final int A00;
                            public final Drawable A01;
                            public final FbUserSession A02;

                            {
                                C24750yX.A0G(fbUserSessionA06, 1);
                                this.A02 = fbUserSessionA06;
                                this.A01 = drawableCsA;
                                this.A00 = i2;
                            }

                            @Override // p000X.C1H4
                            public C1GB render(C479229a c479229a) {
                                C24750yX.A0G(c479229a, 0);
                                C2GG c2ggA05 = C2GF.A05(c479229a.A06);
                                c2ggA05.A2T(this.A01);
                                c2ggA05.A2P(this.A00);
                                c2ggA05.A0p(16.0f);
                                c2ggA05.A0a(16.0f);
                                c2ggA05.A2U(ImageView.ScaleType.CENTER);
                                c2ggA05.A0D();
                                C2GF c2gf = c2ggA05.A00;
                                C24750yX.A0C(c2gf);
                                return c2gf;
                            }
                        };
                    }
                } : null;
                final boolean z3 = false;
                C2ZV c2zv = AbstractC53232Yy.A00() ? null : new C2YB(new C2ZU(EnumC34131dQ.A77), (C4AE) c2y4.A06.getValue(), ((MigColorScheme) this.A00).BCP(), C2Y4.A02(c2y4)) { // from class: X.2ZV
                    public final int A00;
                    public final C4F8 A01;
                    public final C4AE A02;
                    public final boolean A03;

                    public C2ZV(C4F8 c4f8, C4AE c4ae, int i2, boolean z4) {
                        C24750yX.A0G(c4ae, 1);
                        this.A02 = c4ae;
                        this.A01 = c4f8;
                        this.A00 = i2;
                        this.A03 = z4;
                    }

                    @Override // p000X.C2YB
                    public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
                        C3d3 c3d3 = (C3d3) obj;
                        C24750yX.A0G(c41681s6, 0);
                        C24750yX.A0G(c3d3, 1);
                        Context context2 = c41681s6.A0C;
                        C24750yX.A0C(context2);
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context2, null, 65552);
                        FbUserSession fbUserSession3 = C19p.A07;
                        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                        if (((C52992Xz) c3d3).A01.A00(C52482Un.A03) != null) {
                            return new C1H4(this.A02.CsA(fbUserSessionA06, this.A01), fbUserSessionA06, this.A00, this.A03) { // from class: X.2Zc
                                public final int A00;
                                public final Drawable A01;
                                public final FbUserSession A02;
                                public final boolean A03;

                                public C53262Zc(Drawable drawable, FbUserSession fbUserSessionA062, int i2, boolean z4) {
                                    C24750yX.A0G(fbUserSessionA062, 1);
                                    this.A02 = fbUserSessionA062;
                                    this.A01 = drawable;
                                    this.A00 = i2;
                                    this.A03 = z4;
                                }

                                @Override // p000X.C1H4
                                public C1GB render(C479229a c479229a) {
                                    C24750yX.A0G(c479229a, 0);
                                    if (this.A03) {
                                        return new C78673l8(null, EnumC78663l7.A1L, C0RG.A00, C0RG.A0R);
                                    }
                                    C2GG c2ggA05 = C2GF.A05(c479229a.A06);
                                    c2ggA05.A2T(this.A01);
                                    c2ggA05.A2P(this.A00);
                                    c2ggA05.A0p(16.0f);
                                    c2ggA05.A0a(16.0f);
                                    c2ggA05.A2U(ImageView.ScaleType.CENTER);
                                    c2ggA05.A0D();
                                    C2GF c2gf = c2ggA05.A00;
                                    C24750yX.A0F(c2gf);
                                    return c2gf;
                                }
                            };
                        }
                        return null;
                    }
                };
                C4AE c4ae = (C4AE) c2y4.A06.getValue();
                MigColorScheme migColorScheme = (MigColorScheme) this.A00;
                C2ZW c2zw = new C2YB(fbUserSession2, c4ae, migColorScheme.BCP()) { // from class: X.2ZW
                    public final int A00;
                    public final FbUserSession A01;
                    public final C4AE A02;

                    public C2ZW(FbUserSession fbUserSession22, C4AE c4ae2, int i2) {
                        C24750yX.A0G(c4ae2, 2);
                        this.A01 = fbUserSession22;
                        this.A02 = c4ae2;
                        this.A00 = i2;
                    }

                    @Override // p000X.C2YB
                    public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
                        C3d3 c3d3 = (C3d3) obj;
                        C24750yX.A0G(c3d3, 1);
                        if (((C52992Xz) c3d3).A01.A00(C2Xs.A01) == null) {
                            return null;
                        }
                        return new C1H4(this.A01, this.A02, this.A00) { // from class: X.33M
                            public final int A00;
                            public final FbUserSession A01;
                            public final C4AE A02;

                            {
                                this.A01 = fbUserSession;
                                this.A00 = i;
                                this.A02 = c4ae;
                            }

                            @Override // p000X.C1H4
                            public C1GB render(C479229a c479229a) {
                                C24750yX.A0G(c479229a, 0);
                                C2GG c2ggA05 = C2GF.A05(c479229a.A06);
                                c2ggA05.A2T(this.A02.CsA(this.A01, new C2ZU(EnumC34131dQ.A1l)));
                                c2ggA05.A2P(this.A00);
                                c2ggA05.A0p(16.0f);
                                c2ggA05.A0a(16.0f);
                                c2ggA05.A2O();
                                c2ggA05.A0D();
                                C2GF c2gf = c2ggA05.A00;
                                C24750yX.A0C(c2gf);
                                return c2gf;
                            }
                        };
                    }
                };
                if (AbstractC53232Yy.A00()) {
                    c2y4.A02.A00.get();
                    c28465DbG = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340331735421700L) ? new C28465DbG(migColorScheme.Az7()) : null;
                }
                C2ZX c2zx = new C2YB(fbUserSession22, migColorScheme) { // from class: X.2ZX
                    public final FbUserSession A00;
                    public final MigColorScheme A01;

                    public C2ZX(FbUserSession fbUserSession22, MigColorScheme migColorScheme2) {
                        this.A00 = fbUserSession22;
                        this.A01 = migColorScheme2;
                    }

                    @Override // p000X.C2YB
                    public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
                        C2V3 c2v3;
                        C3d3 c3d3 = (C3d3) obj;
                        C24750yX.A0G(c3d3, 1);
                        HeterogeneousMap heterogeneousMap = ((C52992Xz) c3d3).A01;
                        C52512Us c52512Us = (C52512Us) heterogeneousMap.A00(C52512Us.A02);
                        if (c52512Us == null || ((c2v3 = (C2V3) heterogeneousMap.A00(C2V3.A01)) != null && c2v3.A00 == 1)) {
                            return null;
                        }
                        List list2 = c52512Us.A01;
                        if (list2 == null && c52512Us.A00 == null) {
                            throw AnonymousClass001.A0P("userKeys and pictureUrls cannot both be empty");
                        }
                        return new C56802ga(this.A00, this.A01, list2, c52512Us.A00);
                    }
                };
                C273418w c273418wA00 = C273518x.A00(67706);
                EnumC35341fo enumC35341fo2 = c2y4.A04;
                EnumC35341fo enumC35341fo3 = EnumC35341fo.A06;
                if (enumC35341fo2 != enumC35341fo3 && enumC35341fo2 != EnumC35341fo.A07) {
                    c273418wA00.A00.get();
                }
                Set setSingleton = Collections.singleton(C2ZY.A03);
                C24750yX.A0C(setSingleton);
                C2ZZ c2zz = new C2YB(migColorScheme2, setSingleton) { // from class: X.2ZZ
                    public static final Set A02 = AbstractC061004r.A0G(new C2ZY[]{C2ZY.A08, C2ZY.A04, C2ZY.A03, C2ZY.A02, C2ZY.A06, C2ZY.A07});
                    public final MigColorScheme A00;
                    public final Set A01;

                    public C2ZZ(MigColorScheme migColorScheme2, Set setSingleton2) {
                        this.A00 = migColorScheme2;
                        this.A01 = setSingleton2;
                    }

                    @Override // p000X.C2YB
                    public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
                        Integer num;
                        C3d3 c3d3 = (C3d3) obj;
                        C24750yX.A0G(c41681s6, 0);
                        C24750yX.A0G(c3d3, 1);
                        C2Uu c2Uu = (C2Uu) ((C52992Xz) c3d3).A01.A00(C2Uu.A01);
                        C2ZY c2zy = c2Uu != null ? c2Uu.A00 : null;
                        if (c2zy == null || !this.A01.contains(c2zy)) {
                            return null;
                        }
                        C85443yT c85443yT = (C85443yT) AbstractC272018e.A05(68257);
                        Context context2 = c41681s6.A0C;
                        C24750yX.A0C(context2);
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context2, null, 65552);
                        FbUserSession fbUserSession3 = C19p.A07;
                        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                        switch (c2zy.ordinal()) {
                            case 0:
                                throw AnonymousClass002.A05(c2zy, "Unsupported send state: ", AnonymousClass001.A0k());
                            case 1:
                                num = C0RG.A00;
                                break;
                            case 2:
                                num = C0RG.A01;
                                break;
                            case 3:
                                num = C0RG.A0C;
                                break;
                            case 4:
                                num = C0RG.A0N;
                                break;
                            case 5:
                            case 6:
                                num = C0RG.A0Y;
                                break;
                            default:
                                throw C18N.A16();
                        }
                        MigColorScheme migColorScheme2 = this.A00;
                        C24750yX.A0G(fbUserSessionA06, 0);
                        C24750yX.A0G(num, 1);
                        C45761zk c45761zk = (C45761zk) ((C85453yU) c85443yT.A00.A00.get()).A00.A00.get();
                        int iIntValue = num.intValue();
                        int iA05 = c45761zk.A05(iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? C85453yU.A02 : C85453yU.A03 : C85453yU.A01 : C85453yU.A05 : C85453yU.A04, C85453yU.A06);
                        int iBCP = (iIntValue == 0 || iIntValue == 1 || iIntValue == 2 || iIntValue == 3) ? migColorScheme2.BCP() : migColorScheme2.B98();
                        C2GG c2ggA05 = C2GF.A05(c41681s6);
                        c2ggA05.A2S(iA05);
                        c2ggA05.A2P(iBCP);
                        c2ggA05.A0p(16.0f);
                        c2ggA05.A0a(16.0f);
                        c2ggA05.A2U(ImageView.ScaleType.FIT_CENTER);
                        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                            c2ggA05.A0D();
                        }
                        return c2ggA05.A00;
                    }
                };
                if (!(enumC35341fo2 == enumC35341fo3)) {
                    if (!(enumC35341fo2 == EnumC35341fo.A07)) {
                        if ((enumC35341fo2 == EnumC35341fo.A0F) || (C2Y4.A01(c2y4) && !((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343273787696930L))) {
                            final int iB7L2 = migColorScheme2.B7L();
                            final float f2 = 14.0f;
                            c2yb2 = new C2YB(iB7L2, f2, z3) { // from class: X.3jA
                                public final float A00;
                                public final int A01;
                                public final boolean A02;

                                {
                                    this.A01 = iB7L2;
                                    this.A00 = f2;
                                    this.A02 = z3;
                                }

                                @Override // p000X.C2YB
                                public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
                                    C1GB c78973ll;
                                    C3d3 c3d3 = (C3d3) obj;
                                    C24750yX.A0G(c41681s6, 0);
                                    C24750yX.A0G(c3d3, 1);
                                    C02M.A05("UnreadBadgeRenderer.render", -705809258);
                                    try {
                                        if (((C52992Xz) c3d3).A04) {
                                            c78973ll = new C78973ll(this.A01, 8.0f, this.A00);
                                        } else if (this.A02) {
                                            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                                            anonymousClass273A01.A1o(C28u.CENTER);
                                            anonymousClass273A01.A0p(this.A00);
                                            anonymousClass273A01.A0Z(0.0f);
                                            c78973ll = anonymousClass273A01.A00;
                                        } else {
                                            c78973ll = null;
                                        }
                                        C02M.A00(-754003621);
                                        return c78973ll;
                                    } catch (Throwable th) {
                                        C02M.A00(2110341212);
                                        throw th;
                                    }
                                }
                            };
                        } else if (enumC35341fo2 == EnumC35341fo.A0A) {
                            C0M4 c0m4 = c2y4.A02.A00;
                            c0m4.get();
                            if (!C28B.A00()) {
                                c0m4.get();
                                if (!C28B.A01(fbUserSession22)) {
                                    z = false;
                                }
                                if (z) {
                                    final int iBOd = migColorScheme2.BOd();
                                    final int iB7L3 = migColorScheme2.B7L();
                                    C0M4 c0m42 = c2y4.A02.A00;
                                    final long jA0B = C18N.A0B(C1CO.A04(c0m42), 72621806711800665L);
                                    final C54022as c54022as = (C54022as) C273418w.A0D(c2y4.A03);
                                    c0m42.get();
                                    final boolean zA00 = C28B.A00();
                                    c2yb2 = new C2YB(c54022as, iBOd, iB7L3, jA0B, zA00) { // from class: X.4X4
                                        public final int A00;
                                        public final int A01;
                                        public final long A02;
                                        public final C54022as A03;
                                        public final boolean A04;

                                        {
                                            C24750yX.A0G(c54022as, 4);
                                            this.A01 = iBOd;
                                            this.A00 = iB7L3;
                                            this.A02 = jA0B;
                                            this.A03 = c54022as;
                                            this.A04 = zA00;
                                        }

                                        @Override // p000X.C2YB
                                        public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
                                            C3d3 c3d3 = (C3d3) obj;
                                            boolean zA0V = C24750yX.A0V(c41681s6, c3d3);
                                            C52992Xz c52992Xz = (C52992Xz) c3d3;
                                            if (!c52992Xz.A04) {
                                                return null;
                                            }
                                            HeterogeneousMap heterogeneousMap = c52992Xz.A01;
                                            AnonymousClass289 anonymousClass289 = C2V7.A02;
                                            C2V7 c2v7 = (C2V7) heterogeneousMap.A00(anonymousClass289);
                                            long j = c2v7 != null ? c2v7.A00 : 1L;
                                            if (j == 0) {
                                                j = 1;
                                            }
                                            C2V7 c2v72 = (C2V7) heterogeneousMap.A00(anonymousClass289);
                                            if (c2v72 != null && c2v72.A01 == zA0V) {
                                                return new C78973ll(this.A00, 20.0f, 20.0f);
                                            }
                                            if (j <= 0) {
                                                return null;
                                            }
                                            int i2 = this.A01;
                                            int i3 = this.A00;
                                            long j2 = this.A02;
                                            ThreadKey threadKey2 = c52992Xz.A00;
                                            C54022as c54022as2 = this.A03;
                                            boolean z4 = this.A04;
                                            C24750yX.A0G(threadKey2, 5);
                                            C4QM c4qm = new C4QM();
                                            c4qm.A01 = i2;
                                            c4qm.A00 = i3;
                                            c4qm.A02 = j;
                                            c4qm.A03 = j2;
                                            c4qm.A04 = threadKey2;
                                            c4qm.A05 = c54022as2;
                                            c4qm.A06 = z4;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            return c4qm;
                                        }
                                    };
                                }
                            }
                            z = true;
                            if (z) {
                            }
                        }
                    }
                }
                return new C2YB(c2zj, c2zs, c2zv, c2zw, c28465DbG, new C53242Za(c2zx, c2zz, c2yb2)) { // from class: X.2YC
                    public final InterfaceC22037AeZ A00;
                    public final C2YB[] A01;

                    public C2YC(InterfaceC22037AeZ c2zj2, C2YB... c2ybArr) {
                        this.A00 = c2zj2;
                        this.A01 = c2ybArr;
                    }

                    @Override // p000X.C2YB
                    public C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
                        Integer numValueOf;
                        C1GB c1gbCpm;
                        C24750yX.A0G(c41681s6, 0);
                        C2YB[] c2ybArr = this.A01;
                        ArrayList arrayList2 = new ArrayList();
                        int length = c2ybArr.length;
                        int i2 = 0;
                        int i3 = 0;
                        while (true) {
                            numValueOf = null;
                            if (i3 >= length) {
                                break;
                            }
                            C2YB c2yb22 = c2ybArr[i3];
                            if (c2yb22 != null && (c1gbCpm = c2yb22.Cpm(c41681s6, obj, obj2)) != null) {
                                arrayList2.add(c1gbCpm);
                            }
                            i3++;
                        }
                        if (arrayList2.isEmpty()) {
                            return null;
                        }
                        InterfaceC22037AeZ interfaceC22037AeZ = this.A00;
                        if (interfaceC22037AeZ != null) {
                            Resources resources = c41681s6.A0C.getResources();
                            C24750yX.A0C(resources);
                            numValueOf = Integer.valueOf(interfaceC22037AeZ.Cs9(resources));
                        }
                        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                        anonymousClass273A01.A2R(C28u.CENTER);
                        for (Object obj3 : arrayList2) {
                            int i4 = i2 + 1;
                            if (i2 < 0) {
                                AbstractC16250gj.A1L();
                                throw C0RU.createAndThrow();
                            }
                            C1GB c1gb = (C1GB) obj3;
                            if (numValueOf == null || i2 == 0) {
                                anonymousClass273A01.A2P(c1gb);
                            } else {
                                C2GO c2goA00 = C2GL.A00(c41681s6);
                                c2goA00.A2P(c1gb);
                                c2goA00.A1y(AnonymousClass277.START, numValueOf.intValue());
                                anonymousClass273A01.A2O(c2goA00);
                            }
                            i2 = i4;
                        }
                        return anonymousClass273A01.A00;
                    }
                };
            case 20:
                C3Jk c3Jk = new C3Jk(new C2Z1(), new C2YW());
                Object obj = this.A00;
                Object obj2 = this.A01;
                c3Jk.A01(new ED7(3, obj, obj2));
                new ED7(4, obj, obj2).invoke(c3Jk.A00);
                return c3Jk.A00();
            case 21:
                C51582Qd c51582Qd = (C51582Qd) this.A01;
                C479229a c479229a = (C479229a) this.A00;
                FbUserSession fbUserSession3 = c51582Qd.A01;
                AbstractC90674Kz abstractC90674Kz = c51582Qd.A03;
                C0X0 c0x0 = c51582Qd.A00;
                InterfaceC88804Cb interfaceC88804Cb = c51582Qd.A04;
                MigColorScheme migColorScheme2 = c51582Qd.A08;
                C29B c29b = c51582Qd.A06;
                AbstractC480329m.A00(c479229a);
                C24750yX.A0G(abstractC90674Kz, 1);
                C2Y2 c2y2 = (C2Y2) abstractC90674Kz.A00(68247);
                Context contextA00 = AbstractC480329m.A00(c479229a);
                EnumC35341fo enumC35341fo4 = c29b.A02;
                C24750yX.A0G(fbUserSession3, 0);
                C24750yX.A0G(c0x0, 2);
                C24750yX.A0G(interfaceC88804Cb, 3);
                C24750yX.A0G(migColorScheme2, 4);
                C24750yX.A0G(enumC35341fo4, 5);
                C2Y3 c2y3 = new C0JW(contextA00, c0x0, interfaceC88804Cb, enumC35341fo4, migColorScheme2) { // from class: X.2Y3
                    public final Context A00;
                    public final C0X0 A01;
                    public final InterfaceC88804Cb A02;
                    public final EnumC35341fo A03;
                    public final MigColorScheme A04;

                    public C2Y3(Context contextA002, C0X0 c0x02, InterfaceC88804Cb interfaceC88804Cb2, EnumC35341fo enumC35341fo42, MigColorScheme migColorScheme22) {
                        this.A00 = contextA002;
                        this.A01 = c0x02;
                        this.A02 = interfaceC88804Cb2;
                        this.A04 = migColorScheme22;
                        this.A03 = enumC35341fo42;
                    }

                    public boolean equals(Object obj3) {
                        if (this != obj3) {
                            if (obj3 instanceof C2Y3) {
                                C2Y3 c2y32 = (C2Y3) obj3;
                                if (!C24750yX.areEqual(this.A00, c2y32.A00) || !C24750yX.areEqual(this.A01, c2y32.A01) || !C24750yX.areEqual(this.A02, c2y32.A02) || !C24750yX.areEqual(this.A04, c2y32.A04) || this.A03 != c2y32.A03) {
                                }
                            }
                            return false;
                        }
                        return true;
                    }

                    public int hashCode() {
                        return C18N.A07(this.A03, AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A01, C18N.A06(this.A00)))));
                    }
                };
                C03R c03r = c2y2.A00;
                if (C24750yX.areEqual(c03r != null ? c03r.first : null, c2y3)) {
                    return c03r.second;
                }
                C2Y4 c2y42 = new C2Y4(contextA002, c0x02, fbUserSession3, interfaceC88804Cb2, enumC35341fo42, migColorScheme22);
                c2y2.A00 = new C03R(c2y3, c2y42);
                return c2y42;
            case 22:
                C51582Qd c51582Qd2 = (C51582Qd) this.A01;
                C479229a c479229a2 = (C479229a) this.A00;
                FbUserSession fbUserSession4 = c51582Qd2.A01;
                C29B c29b2 = c51582Qd2.A06;
                AbstractC272018e.A05(68253);
                C2T3 c2t3 = new C2T3(AbstractC480329m.A00(c479229a2), fbUserSession4, c29b2.A02);
                ThreadSummary threadSummary = c29b2.A01;
                HeterogeneousMap heterogeneousMap = c29b2.A04;
                C24750yX.A0G(threadSummary, 1);
                C24750yX.A0G(heterogeneousMap, 2);
                C02M.A05("DefaultThreadRowAdapter.getThreadRow", 1089779242);
                try {
                    ThreadKey threadKey2 = threadSummary.A0i;
                    C24750yX.A0C(threadKey2);
                    InterfaceC90074Ie interfaceC90074Ie = InterfaceC90074Ie.A01;
                    C02M.A05("DefaultThreadRowAdapter.createThreadName", -2060989876);
                    try {
                        Object value = ((C2T6) c2t3.A04.getValue()).A00.getValue();
                        C24750yX.A0C(value);
                        C0Kf c0Kf = C2TA.A01;
                        C44K c44kBJ3 = ((C2T9) value).A00.A00.BJ3(c0Kf, threadSummary);
                        if (c44kBJ3 == null) {
                            throw AnonymousClass001.A0P("ThreadName was null. This is a configuration error, since at least one plugin implementation must be enabled and return a value.");
                        }
                        C02M.A00(861866965);
                        C02M.A05("DefaultThreadRowAdapter.createThreadSnippet", 1488571657);
                        try {
                            Object value2 = ((C52352Ts) c2t3.A05.getValue()).A00.getValue();
                            C24750yX.A0C(value2);
                            interfaceC63682uUBJ6 = ((C52382Tv) value2).A00.A00.BJ6(c0Kf, threadSummary);
                            if (interfaceC63682uUBJ6 == null) {
                                interfaceC63682uUBJ6 = InterfaceC63682uU.A01;
                            }
                            C02M.A00(766232032);
                            zA0H = C2P5.A0H(threadSummary);
                            C02M.A05("DefaultThreadRowAdapter.createThreadMetadata", -1881159811);
                        } catch (Throwable th) {
                            th = th;
                            i = -1199859654;
                        }
                        try {
                            C35821gg c35821ggA01 = C35811gf.A01(heterogeneousMap);
                            Object value3 = ((C2UK) c2t3.A03.getValue()).A00.getValue();
                            C24750yX.A0C(value3);
                            ArrayList arrayListB0I = ((C2UN) value3).A00.A00.B0I();
                            C24750yX.A0C(arrayListB0I);
                            Iterator it = arrayListB0I.iterator();
                            while (it.hasNext()) {
                                AnonymousClass499 anonymousClass499 = (AnonymousClass499) it.next();
                                if (anonymousClass499 == null) {
                                    C24750yX.A08();
                                    throw C0RU.createAndThrow();
                                }
                                c35821ggA01.A02(anonymousClass499.Auy(), anonymousClass499.B07(threadSummary));
                            }
                            HeterogeneousMap heterogeneousMapA00 = c35821ggA01.A00();
                            C02M.A00(1445651538);
                            C52992Xz c52992Xz = new C52992Xz(threadKey2, heterogeneousMapA00, interfaceC90074Ie, c44kBJ3, interfaceC63682uUBJ6, zA0H);
                            C02M.A00(804446682);
                            return c52992Xz;
                        } catch (Throwable th2) {
                            th = th2;
                            i = -1514285738;
                            C02M.A00(i);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i = -296584338;
                    }
                } catch (Throwable th4) {
                    C02M.A00(-1428871719);
                    throw th4;
                }
            case 23:
                C58042ip c58042ip = (C58042ip) this.A01;
                if (c58042ip.A0C == null) {
                    InterfaceC76563fY interfaceC76563fY = (InterfaceC76563fY) c58042ip.A0A.invoke();
                    Context context2 = (Context) this.A00;
                    ConnectionConfig connectionConfig = c58042ip.A01;
                    if (connectionConfig == null) {
                        str = DexStore.CONFIG_FILENAME;
                    } else {
                        InterfaceC76323f1 interfaceC76323f1 = c58042ip.A03;
                        if (interfaceC76323f1 == null) {
                            str = "callback";
                        } else if (interfaceC76563fY.start(context2, connectionConfig, interfaceC76323f1, c58042ip.A02)) {
                            c58042ip.A0C = interfaceC76563fY;
                            c58042ip.A05.A02(interfaceC76563fY, null);
                            c58042ip.A06.A01(interfaceC76563fY);
                        } else {
                            C18960nH.A0F("MqttDozeAwareClientWrapper", "Error creating client. Will retry again later");
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 24:
                int iOrdinal = ((EnumC39691oF) this.A00).ordinal();
                if (iOrdinal == 0) {
                    return AbstractC272018e.A05(16443);
                }
                if (iOrdinal == 1) {
                    return AbstractC272018e.A05(16447);
                }
                if (iOrdinal == 3) {
                    return C272118f.A01(16433);
                }
                if (iOrdinal == 2) {
                    return C272118f.A01(65730);
                }
                throw C18N.A16();
            default:
                C35391ft c35391ft = (C35391ft) this.A01;
                c35391ft.A00 = true;
                Object objInvoke = ((Function1) this.A00).invoke(c35391ft);
                c35391ft.A00 = false;
                return objInvoke;
        }
    }
}
