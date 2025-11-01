package p000X;

import android.content.Context;
import android.content.IntentFilter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.state.gen.State;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.8JB */
/* loaded from: classes5.dex */
public final class C8JB implements C4H3 {
    public int A00;
    public int A01;
    public C8JC A02;
    public C8I3 A03;
    public C1q9 A04;
    public ImmutableList A05;
    public Function0 A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public C8I3 A0C;
    public boolean A0D;
    public final Context A0E;
    public final FbUserSession A0F;
    public final InterfaceC22094Afc A0G;
    public final C9a6 A0H;
    public final AbstractC1919993c A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final C273418w A0P;
    public final C273418w A0Q;
    public final C273418w A0R;
    public final C273418w A0S;
    public final C273418w A0T;
    public final C273418w A0U;
    public final C273418w A0V;
    public final C273418w A0W;
    public final C273418w A0X;
    public final C273418w A0Y;
    public final C273418w A0Z;
    public final C273418w A0a;
    public final C273418w A0b;
    public final C273418w A0c;
    public final C273418w A0d;
    public final C273418w A0e;
    public final C273418w A0f;
    public final C273418w A0g;
    public final C273418w A0h;
    public final C273418w A0i;
    public final C273418w A0j;
    public final C273418w A0k;
    public final C273418w A0l;
    public final C4BO A0m;
    public final InterfaceC22214Ahr A0n;
    public final C4JB A0o;
    public final AbstractC191298zS A0p;
    public final Set A0q;
    public final C273418w A0r;

    public C8JB(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0F = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0E = contextA00;
        this.A0K = AbstractC29061Hl.A02(fbUserSession, 68165);
        this.A0J = AbstractC29061Hl.A02(fbUserSession, 66071);
        this.A0l = AbstractC29061Hl.A02(fbUserSession, 67691);
        this.A0r = AbstractC29061Hl.A02(fbUserSession, 66018);
        this.A0f = AbstractC29061Hl.A02(fbUserSession, 65713);
        this.A0c = AbstractC29061Hl.A02(fbUserSession, 66477);
        this.A0d = AbstractC29061Hl.A02(fbUserSession, 68132);
        this.A0O = AbstractC29061Hl.A02(fbUserSession, 66475);
        this.A0M = AbstractC29061Hl.A02(fbUserSession, 66396);
        this.A0g = AbstractC29061Hl.A02(fbUserSession, 65971);
        this.A0a = AbstractC29061Hl.A02(fbUserSession, 66438);
        this.A0e = AbstractC29061Hl.A02(fbUserSession, 68177);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A0T = C273318u.A01(contextA002, 66431);
        Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA003);
        this.A0S = C273318u.A01(contextA003, 66397);
        this.A0i = C273318u.A00(69082);
        Context contextA004 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA004);
        this.A0R = C273318u.A01(contextA004, 98471);
        this.A0X = C273318u.A00(66851);
        this.A0k = C273518x.A00(16398);
        this.A0P = C273518x.A00(16422);
        this.A0b = C273518x.A00(98454);
        this.A0Y = C273518x.A00(65663);
        this.A0j = C27791Ba.A00(contextA00, 49494);
        this.A0N = C273318u.A00(69391);
        this.A0U = C273318u.A00(67190);
        Context contextA005 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA005);
        this.A0V = C273318u.A01(contextA005, 66727);
        this.A0Z = C273318u.A00(68171);
        this.A0W = C273518x.A00(66440);
        this.A0h = C273318u.A00(67102);
        this.A0Q = C273318u.A00(67836);
        this.A0L = C273318u.A00(67101);
        this.A0q = new CopyOnWriteArraySet();
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        this.A05 = immutableListM410of;
        this.A0C = C8I3.NONE;
        this.A03 = C8I3.AVATAR_SDK_PRESETS;
        this.A0m = new C188478uY(this, 9);
        this.A0p = new C191408zd(this, 8);
        this.A0o = new C188508ub(this, 5);
        this.A0I = new C191398zc(this, 6);
        this.A0H = new C191388zb(this, 1);
        this.A0G = new C191378za(this, 2);
        this.A0n = new C1916791i(this, 7);
        this.A02 = C8JC.A08;
    }

    public static final C8HU A00(C8JB c8jb) {
        return (C8HU) c8jb.A0r.A00.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final C8I3 A01() {
        C273418w.A0G(this.A0V);
        ImmutableList immutableListA0F = A0F();
        C8JC c8jc = this.A02;
        if (c8jc != null) {
            int iOrdinal = c8jc.ordinal();
            if (iOrdinal == 2) {
                return C8I3.FILTERS;
            }
            if (iOrdinal == 3) {
                return C8I3.AVATAR_SDK_PRESETS;
            }
            if (iOrdinal == 5) {
                return C8I3.AVATAR_BACKGROUND;
            }
            if (iOrdinal == 1) {
                return C8I3.BACKGROUND;
            }
        }
        int iA08 = C18N.A08(C1CO.A08(), 36593228739642744L);
        C8I3 c8i3 = C8I3.EFFECT;
        return (iA08 < 0 || iA08 >= immutableListA0F.size()) ? c8i3 : (C8I3) immutableListA0F.get(iA08);
    }

    private final void A02() {
        C1917591s c1917591s;
        C63012tB c63012tB;
        ((C49W) this.A0f.A00.get()).CpX(this.A0p);
        ((C40561pr) this.A0e.A00.get()).A02(this.A0m);
        A00(this).A0A(this.A0I);
        ((C175558Hj) this.A0a.A00.get()).A03(this.A0H);
        C175488Hc c175488Hc = (C175488Hc) this.A0l.A00.get();
        InterfaceC22094Afc interfaceC22094Afc = this.A0G;
        C24750yX.A0G(interfaceC22094Afc, 0);
        c175488Hc.A0X.remove(interfaceC22094Afc);
        ((C40601pw) this.A0d.A00.get()).A03(this.A0o);
        ((InterfaceC22289Aj9) this.A0K.A00.get()).Cov(this.A0n);
        FbUserSession fbUserSession = this.A0F;
        if (!((FbUserSessionImpl) fbUserSession).A04 && (c1917591s = (C1917591s) AbstractC29061Hl.A06(fbUserSession, 66235)) != null) {
            if (c1917591s.A02 && (c63012tB = c1917591s.A00) != null) {
                c1917591s.A03.unregisterReceiver(c63012tB);
            }
            c1917591s.A02 = false;
        }
        Function0 function0 = this.A06;
        if (function0 != null) {
            function0.invoke();
        }
        this.A06 = null;
    }

    private final void A03(C8I3 c8i3) {
        if (A0E() != c8i3) {
            C8JC c8jc = this.A02;
            if (c8jc == C8JC.A06) {
                this.A0C = c8i3;
            } else if (c8jc == C8JC.A04) {
                this.A03 = c8i3;
            }
            for (AbstractC200799fs abstractC200799fs : this.A0q) {
                if (abstractC200799fs instanceof C1916591g) {
                    C1916591g c1916591g = (C1916591g) abstractC200799fs;
                    if (3 - c1916591g.f623$t == 0) {
                        C8Km.A02((C8Km) c1916591g.A00);
                    }
                }
            }
            AbstractC165617oR.A0M(this.A0e).A04(EnumC175668Hv.A0A);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:239:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0218  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(C8I3 c8i3, final C8JB c8jb) {
        Object value;
        C8I3 c8i32;
        int size;
        int iA08;
        ImmutableList immutableListBuild;
        EffectItem effectItem;
        C9Cp c9Cp;
        boolean z;
        boolean z2;
        c8jb.A0S.A00.get();
        if (A00(c8jb).A05().isEmpty()) {
            immutableListBuild = ImmutableList.copyOf((Collection) Collections.nCopies(10, C92Q.A06));
        } else {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG c4ggA0e = C18N.A0e(A00(c8jb).A07(c8i3));
            while (c4ggA0e.hasNext()) {
                EffectItem effectItem2 = (EffectItem) c4ggA0e.next();
                if (!AbstractC165627oS.A0f(c8jb.A0O).A0G() || (!effectItem2.A0w && !effectItem2.A0v)) {
                    C24750yX.A0F(effectItem2);
                    CallModel callModelA00 = AbstractC186988qx.A00(c8jb.A0e.A00);
                    if (!effectItem2.A06() || (C8R2.A00(callModelA00) > 1 && (!AbstractC165637oT.A0m(c8jb.A0f).A0N || C18N.A1X((InterfaceC88924Cq) ((C205379ol) C273418w.A0D(c8jb.A0L)).A00.get(), 36316577007807717L)))) {
                        builder.add((Object) new C9Cp(effectItem2));
                    }
                }
            }
            if (c8i3 == C8I3.AVATAR_BACKGROUND) {
                Iterator it = ((A2B) C273418w.A0D(AbstractC165627oS.A0f(c8jb.A0O).A0G)).A0C.iterator();
                while (it.hasNext()) {
                    builder.add((Object) new C193779Co((InterfaceC22267Ain) it.next()));
                }
            }
            ImmutableList.Builder builder2 = ImmutableList.builder();
            int iOrdinal = c8i3.ordinal();
            if (iOrdinal == 8) {
                C273418w.A0G(c8jb.A0N);
                if (C123985sb.A00(c8jb.A0F)) {
                    value = C92Q.A07.getValue();
                    builder2.add(value);
                }
                ImmutableList immutableListA01 = C1C4.A01(builder);
                c8i32 = C8I3.THIRD_PARTY;
                if (c8i3 == c8i32) {
                }
                builder2.addAll(immutableListA01);
                C8HU c8huA00 = A00(c8jb);
                if (C8I3.MULTIPEER == c8i3) {
                }
            } else if (iOrdinal == 1) {
                value = C92Q.A03;
                builder2.add(value);
                ImmutableList immutableListA012 = C1C4.A01(builder);
                c8i32 = C8I3.THIRD_PARTY;
                if (c8i3 == c8i32 && A00(c8jb).A0C() && (effectItem = A00(c8jb).A00) != null) {
                    c9Cp = new C9Cp(effectItem);
                    if (((BaseItem) effectItem).A04 == c8i32 && !immutableListA012.contains(c9Cp)) {
                        builder2.add((Object) c9Cp);
                    }
                }
                builder2.addAll(immutableListA012);
                C8HU c8huA002 = A00(c8jb);
                if (C8I3.MULTIPEER == c8i3) {
                    if (!c8huA002.A0B) {
                        size = C8HU.A00(c8huA002).A06.size();
                        iA08 = C18N.A08(C177198Rk.A01(c8huA002.A0L.A00), 36596711956614629L);
                        if (size < iA08) {
                            builder2.add((Object) C92Q.A02);
                        }
                    }
                    immutableListBuild = builder2.build();
                } else {
                    if (c8i32 == c8i3) {
                        size = C8HU.A00(c8huA002).A0D.size();
                        if (!c8huA002.A0C) {
                            iA08 = C18N.A08(AbstractC93744aC.A0L(((C205419op) C273418w.A0D(c8huA002.A0M)).A00), 36595260255832737L);
                            if (size < iA08) {
                            }
                        }
                    }
                    immutableListBuild = builder2.build();
                }
            } else if (iOrdinal == 5) {
                value = C92Q.A04;
                builder2.add(value);
                ImmutableList immutableListA0122 = C1C4.A01(builder);
                c8i32 = C8I3.THIRD_PARTY;
                if (c8i3 == c8i32) {
                    c9Cp = new C9Cp(effectItem);
                    if (((BaseItem) effectItem).A04 == c8i32) {
                        builder2.add((Object) c9Cp);
                    }
                }
                builder2.addAll(immutableListA0122);
                C8HU c8huA0022 = A00(c8jb);
                if (C8I3.MULTIPEER == c8i3) {
                }
            } else if (iOrdinal != 9) {
                if (iOrdinal != 13 || !AbstractC165627oS.A0f(c8jb.A0O).A0G()) {
                }
                builder2.add(value);
                ImmutableList immutableListA01222 = C1C4.A01(builder);
                c8i32 = C8I3.THIRD_PARTY;
                if (c8i3 == c8i32) {
                }
                builder2.addAll(immutableListA01222);
                C8HU c8huA00222 = A00(c8jb);
                if (C8I3.MULTIPEER == c8i3) {
                }
            } else {
                C0M4 c0m4 = c8jb.A0O.A00;
                C8I7 c8i7 = (C8I7) c0m4.get();
                Integer numA00 = C8I7.A00(c8i7);
                c8i7.A04 = numA00;
                if (numA00 != C0RG.A0C) {
                    if (numA00 != C0RG.A0N || ((C2WE) C273418w.A0D(((C8I7) c0m4.get()).A0F)).A00 == null) {
                        value = C92Q.A01;
                    } else {
                        EffectItem effectItem3 = ((C2WE) C273418w.A0D(((C8I7) c0m4.get()).A0F)).A00;
                        if (effectItem3 != null) {
                            value = new C9Cp(effectItem3);
                        }
                    }
                    builder2.add(value);
                }
                ImmutableList immutableListA012222 = C1C4.A01(builder);
                c8i32 = C8I3.THIRD_PARTY;
                if (c8i3 == c8i32) {
                }
                builder2.addAll(immutableListA012222);
                C8HU c8huA002222 = A00(c8jb);
                if (C8I3.MULTIPEER == c8i3) {
                }
            }
        }
        C24750yX.A0C(immutableListBuild);
        if (C24750yX.areEqual(c8jb.A05, immutableListBuild)) {
            return;
        }
        c8jb.A05 = immutableListBuild;
        boolean z3 = true;
        if (c8jb.A0E() == C8I3.THIRD_PARTY) {
            z = c8jb.A08;
        }
        if (c8jb.A0E() == C8I3.MULTIPEER) {
            z2 = c8jb.A07;
        }
        if (!z && !z2) {
            z3 = false;
        }
        c8jb.A0A = z3;
        ((Executor) c8jb.A0P.A00.get()).execute(new Runnable() { // from class: X.942
            public static final String __redex_internal_original_name = "EffectViewSharedStateImpl$maybeUpdateAndNotifyEffectTrayContentsChange$1";

            @Override // java.lang.Runnable
            public final void run() {
                C8JB c8jb2 = this.A00;
                ((InterfaceC22197AhV) C273418w.A0D(c8jb2.A0R)).BTR(C8JB.A00(c8jb2).A05());
            }
        });
        ((Executor) c8jb.A0k.A00.get()).execute(new Runnable() { // from class: X.943
            public static final String __redex_internal_original_name = "EffectViewSharedStateImpl$maybeUpdateAndNotifyEffectTrayContentsChange$2";

            /* JADX WARN: Removed duplicated region for block: B:16:0x006c  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                C207039rv c207039rvA00;
                Integer numValueOf;
                for (AbstractC200799fs abstractC200799fs : this.A00.A0q) {
                    if (abstractC200799fs instanceof C1916591g) {
                        C1916591g c1916591g = (C1916591g) abstractC200799fs;
                        switch (c1916591g.f623$t) {
                            case 2:
                                C8Kn.A00((C8Kn) c1916591g.A00);
                                break;
                            case 3:
                                C8Km.A02((C8Km) c1916591g.A00);
                                break;
                            case 4:
                                C176208Kl c176208Kl = (C176208Kl) c1916591g.A00;
                                if (C8I7.A05(c176208Kl.A01)) {
                                    C0M4 c0m42 = c176208Kl.A02.A00;
                                    if (AbstractC165607oQ.A0l(c0m42).A0E() == C8I3.AVATAR_BACKGROUND) {
                                        numValueOf = AbstractC165607oQ.A0l(c0m42).A0G(((A2B) C273418w.A0D(c176208Kl.A00)).A08);
                                        c207039rvA00 = C176208Kl.A00(c176208Kl);
                                    } else {
                                        C0M4 c0m43 = c176208Kl.A02.A00;
                                        boolean z4 = AbstractC165607oQ.A0l(c0m43).A0A;
                                        c207039rvA00 = C176208Kl.A00(c176208Kl);
                                        if (z4) {
                                            numValueOf = null;
                                        } else {
                                            C8JB c8jbA0l = AbstractC165607oQ.A0l(c0m43);
                                            numValueOf = Integer.valueOf(c8jbA0l.A0A(c8jbA0l.A0C()));
                                        }
                                    }
                                    C21226ADh c21226ADh = new C21226ADh();
                                    c21226ADh.A01 = numValueOf;
                                    c21226ADh.A00 = c207039rvA00.A00;
                                    c21226ADh.A02 = Collections.unmodifiableSet(c207039rvA00.A01);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c176208Kl.A0a(c21226ADh);
                                    break;
                                }
                        }
                    } else {
                        C9RJ c9rj = (C9RJ) abstractC200799fs;
                        if (2 - c9rj.f693$t == 0) {
                            C9AM c9am = (C9AM) c9rj.A00;
                            C9AM.A04(c9am);
                            C8JB c8jbA0i = AbstractC165627oS.A0i(c9am);
                            Integer numA0G = c8jbA0i.A0E().ordinal() == 8 ? c8jbA0i.A0G(((A2B) C273418w.A0D(c8jbA0i.A0M)).A08) : Integer.valueOf(c8jbA0i.A0A(c8jbA0i.A0C()));
                            if (numA0G != null) {
                                c9am.A08(numA0G.intValue());
                            }
                        }
                    }
                }
            }
        });
    }

    private final void A05(C8I3 c8i3, boolean z) {
        C8p4 c8p4A0n;
        FbUserSession fbUserSession;
        String str;
        C0M4 c0m4 = this.A0g.A00;
        InterfaceC22288Aj8 interfaceC22288Aj8 = (InterfaceC22288Aj8) c0m4.get();
        String strA02 = c8i3.A02();
        C24750yX.A0C(strA02);
        C191188zH c191188zH = (C191188zH) interfaceC22288Aj8;
        if (!C191188zH.A04(c191188zH)) {
            AbstractC165637oT.A0n().A04(c191188zH.A01, AbstractC10760Rg.A0Z("BUTTON_EFFECTS_TAB_", strA02), "CALL_UI");
        }
        InterfaceC22288Aj8 interfaceC22288Aj82 = (InterfaceC22288Aj8) c0m4.get();
        String strA022 = c8i3.A02();
        C24750yX.A0C(strA022);
        C191188zH c191188zH2 = (C191188zH) interfaceC22288Aj82;
        boolean zA04 = C191188zH.A04(c191188zH2);
        if (z) {
            if (zA04) {
                return;
            }
            c8p4A0n = AbstractC165637oT.A0n();
            fbUserSession = c191188zH2.A01;
            str = "effects_tab_tap";
        } else {
            if (zA04) {
                return;
            }
            c8p4A0n = AbstractC165637oT.A0n();
            fbUserSession = c191188zH2.A01;
            str = "effects_tab_auto_selected";
        }
        c8p4A0n.A04(fbUserSession, str, strA022);
    }

    public static final void A06(C8JB c8jb) {
        boolean zContains;
        C8JC c8jc = c8jb.A02;
        if (c8jc == C8JC.A08 || c8jc == C8JC.A07) {
            return;
        }
        ImmutableList immutableListA0F = c8jb.A0F();
        C8I3 c8i3A0E = c8jb.A0E();
        C8I3 c8i3 = C8I3.NONE;
        if (c8i3A0E == c8i3) {
            C0M4 c0m4 = c8jb.A0Y.A00;
            C18N.A0R(c0m4).Ac7(AbstractC103204s7.A08, false);
            String strBGH = C18N.A0R(c0m4).BGH(AbstractC103204s7.A0C);
            if (strBGH != null && C8I3.A01(strBGH)) {
                C8I3 c8i3ValueOf = C8I3.valueOf(strBGH);
                C24750yX.A0C(c8i3ValueOf);
                if (immutableListA0F.contains(c8i3ValueOf)) {
                    c8jb.A03(c8i3ValueOf);
                    if (c8i3ValueOf != c8i3) {
                        return;
                    }
                }
            }
            zContains = immutableListA0F.isEmpty();
        } else {
            zContains = immutableListA0F.contains(c8i3A0E);
        }
        if (zContains) {
            return;
        }
        c8jb.A03(c8jb.A01());
    }

    public static final void A07(C8JB c8jb) {
        String str;
        if (((C40601pw) c8jb.A0d.A00.get()).A05()) {
            str = "PICTURE_IN_PICTURE";
        } else {
            if (!c8jb.A0P() || AbstractC165637oT.A1Y(c8jb.A0f)) {
                C0M4 c0m4 = c8jb.A0K.A00;
                InterfaceC22286Aj6 interfaceC22286Aj6 = ((C8GR) ((InterfaceC22289Aj9) c0m4.get())).A09;
                if (interfaceC22286Aj6 == null || interfaceC22286Aj6.getType() != 34 || ((InterfaceC22289Aj9) c0m4.get()).AXR() == 34) {
                    return;
                }
                c8jb.A0I(C8JC.A08);
            }
            str = "VIDEO_STATE";
        }
        c8jb.A0N(str);
        c8jb.A0I(C8JC.A08);
    }

    private final boolean A08(C8I3 c8i3) {
        boolean zA1X;
        if (A00(this).A03(c8i3) <= 0) {
            return false;
        }
        C207989u2 c207989u2 = (C207989u2) C273418w.A0D(this.A0V);
        FbUserSession fbUserSession = this.A0F;
        C8JC c8jc = this.A02;
        C273418w.A0G(this.A0K);
        C24750yX.A0H(c8i3, 1, c8jc);
        if (c8jc == C8JC.A06) {
            if (c8i3 == C8I3.MULTIPEER) {
                return ((C177198Rk) C273418w.A0D(c207989u2.A04)).A02(fbUserSession, null);
            }
            if (c8i3 == C8I3.FILTERS) {
                C273418w.A0D(c207989u2.A02);
                AbstractC93764aE.A0i();
                zA1X = C18N.A1X(C1CO.A08(), 36316057316829709L);
            } else if (c8i3 == C8I3.BACKGROUND) {
                C273418w.A0G(c207989u2.A02);
                AbstractC272018e.A05(66851);
                zA1X = C18N.A1X(C1CO.A08(), 36325222777051340L);
            }
            return !zA1X;
        }
        List list = (List) c207989u2.A05.get(c8jc);
        return list != null && list.contains(c8i3);
    }

    public static final boolean A09(C8JB c8jb) {
        C273418w.A0G(c8jb.A0X);
        boolean zA1X = C18N.A1X(C1CO.A0A(c8jb.A0F), 36325222776854729L);
        if (!c8jb.A0O()) {
            return false;
        }
        C0M4 c0m4 = c8jb.A0c.A00;
        if (((C8HQ) ((InterfaceC22287Aj7) c0m4.get())).A07 < 2) {
            return false;
        }
        InterfaceC22287Aj7 interfaceC22287Aj7 = (InterfaceC22287Aj7) c0m4.get();
        if (zA1X) {
            return (interfaceC22287Aj7.Bb7() && ((InterfaceC22287Aj7) c0m4.get()).D8x()) ? false : true;
        }
        if (((C8HQ) interfaceC22287Aj7).A02 != 1) {
            return ((InterfaceC22287Aj7) c0m4.get()).Bb7();
        }
        c0m4.get();
        return false;
    }

    public int A0A(EffectItem effectItem) {
        if (effectItem == null) {
            return 0;
        }
        return A0B(AbstractC165617oR.A0k(effectItem));
    }

    public int A0B(Long l) {
        if (l != null) {
            Iterator<E> it = this.A05.iterator();
            int i = 0;
            while (it.hasNext()) {
                C92Q c92q = (C92Q) it.next();
                EffectItem effectItemA01 = c92q.A01();
                if (!C24750yX.areEqual(effectItemA01 != null ? AbstractC165617oR.A0k(effectItemA01) : null, l)) {
                    if (!C24750yX.areEqual(c92q instanceof C193779Co ? Long.valueOf(((AD4) ((C193779Co) c92q).A00).A02) : null, l)) {
                        i++;
                    }
                }
                if (i >= 0) {
                    return i;
                }
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EffectItem A0C() {
        boolean z;
        if (A0E() == C8I3.FILTERS) {
            z = ((C177158Rg) C273418w.A0D(this.A0S)).A07();
        }
        return ((this.A02 == C8JC.A07 && ((C177158Rg) C273418w.A0D(this.A0S)).A07()) || (AbstractC165627oS.A0f(this.A0O).A0G() && A0E() == C8I3.THIRD_PARTY) || z) ? A00(this).A01 : A00(this).A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EffectItem A0D() {
        boolean z;
        if (A0E() == C8I3.FILTERS) {
            z = ((C177158Rg) C273418w.A0D(this.A0S)).A07();
        }
        return ((this.A02 == C8JC.A07 && ((C177158Rg) C273418w.A0D(this.A0S)).A07()) || (AbstractC165627oS.A0f(this.A0O).A0G() && A0E() == C8I3.THIRD_PARTY) || z) ? A00(this).A01 : A00(this).A05;
    }

    public C8I3 A0E() {
        int iOrdinal = this.A02.ordinal();
        return iOrdinal != 0 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 5 ? iOrdinal != 1 ? C8I3.NONE : C8I3.BACKGROUND : C8I3.AVATAR_BACKGROUND : this.A03 : C8I3.FILTERS : C8I7.A05(this.A0O) ? C8I3.THIRD_PARTY : this.A0C;
    }

    public ImmutableList A0F() {
        C207989u2 c207989u2 = (C207989u2) C273418w.A0D(this.A0V);
        C8JC c8jc = this.A02;
        C24750yX.A0G(c8jc, 0);
        Iterable iterable = (Iterable) c207989u2.A05.get(c8jc);
        List listA0m = iterable != null ? AbstractC12100Xa.A0m(iterable) : C17700kr.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : listA0m) {
            if (A08((C8I3) obj)) {
                arrayListA0t.add(obj);
            }
        }
        return C18N.A0d(AbstractC12100Xa.A0s(arrayListA0t, new C187428rm(this, 7)));
    }

    public Integer A0G(InterfaceC22267Ain interfaceC22267Ain) {
        return Integer.valueOf(interfaceC22267Ain == null ? 0 : A0B(Long.valueOf(((AD4) interfaceC22267Ain).A02)));
    }

    public void A0H() {
        C273418w.A0D(this.A0S);
        AbstractC93764aE.A0i();
        if (C18N.A1X(C1CO.A08(), 36316057316829709L)) {
            A0I(C8JC.A07);
        } else {
            A0I(C8JC.A06);
            A0J(C8I3.FILTERS);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0I(C8JC c8jc) {
        boolean z;
        if (((C8I7) this.A0O.A00.get()).A0F()) {
            C273418w.A0G(this.A0N);
            if (!C123985sb.A01(this.A0F) && c8jc == C8JC.A06) {
                c8jc = C8JC.A04;
            }
        }
        if (this.A02 != c8jc) {
            this.A02 = c8jc;
            if (!this.A0D) {
                z = c8jc == C8JC.A06;
            }
            this.A0D = z;
            A06(this);
            C0M4 c0m4 = this.A0e.A00;
            C40561pr c40561pr = (C40561pr) c0m4.get();
            EnumC175668Hv enumC175668Hv = EnumC175668Hv.A0A;
            c40561pr.A04(enumC175668Hv);
            C207589tB c207589tB = (C207589tB) C273418w.A0D(this.A0U);
            FbUserSession fbUserSession = this.A0F;
            C8JC c8jc2 = this.A02;
            C24750yX.A0G(c8jc2, 1);
            if (!AbstractC165637oT.A1a(fbUserSession)) {
                if (c207589tB.A02) {
                    if (c8jc2 == C8JC.A08) {
                        long jA01 = C273418w.A01(c207589tB.A03) - c207589tB.A00;
                        InterfaceC22288Aj8 interfaceC22288Aj8 = (InterfaceC22288Aj8) C1C7.A05(fbUserSession, 65971);
                        String str = c207589tB.A01;
                        C191188zH c191188zH = (C191188zH) interfaceC22288Aj8;
                        if (!C191188zH.A04(c191188zH)) {
                            AbstractC165637oT.A0n().A02(c191188zH.A01, new AGJ(ImmutableMap.m425of((Object) TraceFieldType.Duration, (Object) String.valueOf(jA01), (Object) "button", (Object) str), "EFFECT_MENU_CLOSED"), "EFFECT_MENU_CLOSED", "CALL_UI");
                        }
                        c207589tB.A01 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                        c207589tB.A02 = false;
                    }
                } else if (c8jc2 != C8JC.A08) {
                    c207589tB.A00 = C273418w.A01(c207589tB.A03);
                    InterfaceC22288Aj8 interfaceC22288Aj82 = (InterfaceC22288Aj8) C1C7.A05(fbUserSession, 65971);
                    String str2 = c207589tB.A01;
                    C191188zH c191188zH2 = (C191188zH) interfaceC22288Aj82;
                    if (!C191188zH.A04(c191188zH2)) {
                        AbstractC165637oT.A0n().A02(c191188zH2.A01, new AGJ(ImmutableMap.m424of((Object) "button", (Object) str2), "EFFECT_MENU_OPENED"), "EFFECT_MENU_OPENED", "CALL_UI");
                    }
                    c207589tB.A01 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    c207589tB.A02 = true;
                }
            }
            if (this.A02 != C8JC.A08) {
                ((C8I4) C273418w.A0D(this.A0T)).A03(fbUserSession, C8I5.A0C);
                AbstractC272018e.A05(66848);
                AbstractC165617oR.A0N(this.A0J).A0A(C0RG.A0N);
                A04(A0E(), this);
                C0M4 c0m42 = this.A0K.A00;
                if (AbstractC165627oS.A0e(c0m42).A02 == 2) {
                    ((InterfaceC22289Aj9) c0m42.get()).DAQ(0);
                }
            }
            Iterator it = this.A0q.iterator();
            while (it.hasNext()) {
                ((AbstractC200799fs) it.next()).A00();
            }
            if (this.A02 == C8JC.A06) {
                ((InterfaceC22197AhV) C273418w.A0D(this.A0R)).C2R();
                C0M4 c0m43 = this.A0S.A00;
                ((C177158Rg) c0m43.get()).A0A(fbUserSession, true);
                if (C273418w.A0K(this.A0b) && ((C177158Rg) c0m43.get()).A07()) {
                    C0M4 c0m44 = this.A0Y.A00;
                    FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m44);
                    C28051Cd c28051Cd = AbstractC103204s7.A0D;
                    if (!fbSharedPreferencesA0R.Ac7(c28051Cd, false)) {
                        ((C133746Pz) C273418w.A0D(this.A0j)).A01(new C152387Av("[FB-only] New! Try combining lighting with effects and backgrounds."));
                        C18P.A14(c0m44, c28051Cd, true);
                    }
                }
            }
            A05(A0E(), false);
            ((C40561pr) c0m4.get()).A04(enumC175668Hv);
        }
    }

    public void A0J(C8I3 c8i3) {
        C24750yX.A0G(c8i3, 0);
        A0K(c8i3, false, false);
    }

    public void A0K(C8I3 c8i3, boolean z, boolean z2) {
        C8JC c8jc;
        C24750yX.A0G(c8i3, 0);
        if (c8i3 == C8I3.NONE) {
            c8i3 = A01();
        }
        if (A0E() != c8i3) {
            if (A08(c8i3) || !this.A0B) {
                if (c8i3 != C8I3.THIRD_PARTY) {
                    this.A08 = false;
                } else {
                    this.A07 = false;
                }
                A03(c8i3);
                A05(c8i3, z2);
                A04(c8i3, this);
                if (!z || (c8jc = this.A02) == C8JC.A04 || c8jc == C8JC.A02) {
                    return;
                }
                C48c c48cA0A = C273418w.A0A(this.A0Y);
                c48cA0A.CkF(AbstractC103204s7.A0C, this.A0C.A02());
                c48cA0A.commit();
            }
        }
    }

    public void A0L(AbstractC200799fs abstractC200799fs) {
        C1917591s c1917591s;
        C24750yX.A0G(abstractC200799fs, 0);
        Set set = this.A0q;
        set.add(abstractC200799fs);
        if (set.size() == 1) {
            ((C49W) this.A0f.A00.get()).A7U(this.A0p);
            ((C40561pr) this.A0e.A00.get()).A03(this.A0m, C18170lm.A00);
            A00(this).A09(this.A0I);
            ((C175558Hj) this.A0a.A00.get()).A02(this.A0H);
            C175488Hc c175488Hc = (C175488Hc) this.A0l.A00.get();
            InterfaceC22094Afc interfaceC22094Afc = this.A0G;
            C24750yX.A0G(interfaceC22094Afc, 0);
            c175488Hc.A0X.add(interfaceC22094Afc);
            ((C40601pw) this.A0d.A00.get()).A02(this.A0o);
            ((InterfaceC22289Aj9) this.A0K.A00.get()).A6M(this.A0n);
            FbUserSession fbUserSession = this.A0F;
            if (!((FbUserSessionImpl) fbUserSession).A04 && (c1917591s = (C1917591s) AbstractC29061Hl.A06(fbUserSession, 66235)) != null) {
                if (!c1917591s.A02) {
                    c1917591s.A00 = new C63012tB(c1917591s.A0A, "com.facebook.orca.ar.APPLY_AR_TEST_EFFECT");
                    IntentFilter intentFilter = new IntentFilter("com.facebook.orca.ar.APPLY_AR_TEST_EFFECT");
                    C09a c09aA00 = C09a.A00();
                    Context context = c1917591s.A03;
                    C63012tB c63012tB = c1917591s.A00;
                    ((AbstractC09500La) c63012tB).A00 = C09a.A02(c09aA00);
                    C0EK.A00(c63012tB, context, intentFilter, true);
                }
                c1917591s.A02 = true;
            }
            C1q9 c1q9 = this.A04;
            if (c1q9 == null) {
                c1q9 = new C1q9(fbUserSession);
            }
            this.A04 = c1q9;
            this.A06 = c1q9.A02(new C186618qK(this, 16), false);
            A07(this);
        }
    }

    public void A0M(AbstractC200799fs abstractC200799fs) {
        C24750yX.A0G(abstractC200799fs, 0);
        Set set = this.A0q;
        set.remove(abstractC200799fs);
        if (set.isEmpty()) {
            A02();
        }
    }

    public void A0N(String str) {
        C207589tB c207589tB = (C207589tB) this.A0U.A00.get();
        if (((C40531pn) ((C49W) C1C7.A02(null, this.A0F, 65713))).A0N) {
            return;
        }
        c207589tB.A01 = str;
    }

    public boolean A0O() {
        C1q9 c1q9;
        C80023nd c80023ndA01;
        int i;
        C125315v5 c125315v5 = (C125315v5) this.A0Q.A00.get();
        C0M4 c0m4 = this.A0f.A00;
        ThreadKey threadKey = ((C40531pn) ((C49W) c0m4.get())).A05;
        FbUserSession fbUserSession = this.A0F;
        if (!c125315v5.A01(fbUserSession, threadKey) && ((C8BV) this.A0Z.A00.get()).A01(fbUserSession, C0RG.A00)) {
            C1q9 c1q92 = this.A04;
            if (c1q92 == null) {
                c1q92 = new C1q9(fbUserSession);
            }
            this.A04 = c1q92;
            C80023nd c80023ndA012 = c1q92.A01();
            if (c80023ndA012 == null || !C8JG.A00(c80023ndA012).A00()) {
                AbstractC272018e.A05(66453);
                C0M4 c0m42 = this.A0e.A00;
                AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c0m42.get()).A01();
                InterfaceC881448s interfaceC881448s = State.CONVERTER;
                C24750yX.A0D(interfaceC881448s);
                State state = (State) abstractC186988qxA01.A06(interfaceC881448s);
                AbstractC186988qx abstractC186988qxA012 = ((C40561pr) c0m42.get()).A01();
                InterfaceC881448s interfaceC881448s2 = CallModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s2);
                CallModel callModel = (CallModel) abstractC186988qxA012.A05(interfaceC881448s2);
                boolean z = (callModel != null && (((i = callModel.inCallState) == 4 || i == 1) && callModel.inviteRequestedVideo)) || state.callState == 2 || !((c1q9 = this.A04) == null || (c80023ndA01 = c1q9.A01()) == null || !AbstractC189448wA.A00(c80023ndA01).A01());
                if (C123995sc.A00() && z && ((C49W) c0m4.get()).BYq() && !A0P()) {
                    C1q9 c1q93 = this.A04;
                    if (c1q93 == null) {
                        c1q93 = new C1q9(fbUserSession);
                    }
                    this.A04 = c1q93;
                    C80023nd c80023ndA013 = c1q93.A01();
                    if (c80023ndA013 == null || !C8JG.A00(c80023ndA013).A00()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @NeverInline
    public boolean A0P() {
        C8JC c8jc = this.A02;
        return c8jc == C8JC.A06 || c8jc == C8JC.A07 || c8jc == C8JC.A04 || c8jc == C8JC.A02 || c8jc == C8JC.A05;
    }

    @Override // p000X.C4H3
    public void AG0() {
        if (C18N.A1X(C1CO.A08(), 36323887042941770L)) {
            A02();
        }
    }
}
