package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Vt */
/* loaded from: classes4.dex */
public final class C135236Vt extends C4LP implements CallerContextable {
    public static final String __redex_internal_original_name = "MarketplaceBannerNotification";
    public C0X0 A00;
    public FbUserSession A01;
    public C4FJ A02;
    public C4FJ A03;
    public C58462jc A04;
    public C58462jc A05;
    public LithoView A06;
    public InterfaceC187048r6 A07;
    public ThreadSummary A08;
    public User A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public InterfaceC76673fl A0D;
    public C7SZ A0E;
    public final C0M4 A0F;
    public final C0M4 A0G;
    public final C0M4 A0H;
    public final C0M4 A0I;
    public final C0M4 A0J;
    public final C0M4 A0K;
    public final C0M4 A0L;
    public final C0M4 A0M;
    public final C0M4 A0N;
    public final C6W6 A0O;
    public final C6W6 A0P;
    public final C6W6 A0Q;
    public final C6W6 A0R;
    public final C6W8 A0S;
    public final C6W7 A0T;
    public final C6W5 A0U;
    public final C6W2 A0V;
    public final C6W3 A0W;
    public final C6W3 A0X;
    public final C6WG A0Y;
    public final C6WI A0Z;
    public final C6WH A0a;
    public final C6W4 A0b;
    public final C6WF A0c;
    public final C6WJ A0d;
    public final C6WC A0e;
    public final C6W1 A0f;
    public final C135266Vw A0g;
    public final String A0h;
    public final InterfaceC12750aj A0i;
    public final C1GO A0j;
    public final C186188pa A0k;
    public final C135246Vu A0l;
    public final C6WB A0m;
    public final C6W9 A0n;
    public final C6WA A0o;
    public final C135256Vv A0p;
    public final InterfaceC12750aj A0q;

    public C135236Vt(C45U c45u) {
        String str;
        super(__redex_internal_original_name);
        this.A0l = (C135246Vu) AbstractC272018e.A09(null, 49329);
        this.A0k = (C186188pa) AbstractC272018e.A09(null, 170);
        this.A0j = (C1GO) C272118f.A01(65725);
        this.A0p = (C135256Vv) AbstractC272018e.A09(null, 69316);
        C135266Vw c135266Vw = (C135266Vw) AbstractC272018e.A09(null, 49330);
        this.A0g = c135266Vw;
        C6W1 c6w1 = (C6W1) AbstractC272018e.A09(null, 49331);
        this.A0f = c6w1;
        C271918d c271918d = new C271918d((InterfaceC76673fl) null, 49347);
        this.A0I = c271918d;
        C6W2 c6w2 = (C6W2) AbstractC272018e.A09(null, 49332);
        this.A0V = c6w2;
        C6W3 c6w3 = (C6W3) AbstractC272018e.A09(null, 49333);
        this.A0W = c6w3;
        C6W3 c6w32 = (C6W3) AbstractC272018e.A09(null, 49333);
        this.A0X = c6w32;
        C6W4 c6w4 = (C6W4) AbstractC272018e.A09(null, 49334);
        this.A0b = c6w4;
        C6W5 c6w5 = (C6W5) AbstractC272018e.A09(null, 49335);
        this.A0U = c6w5;
        C6W7 c6w7 = (C6W7) AbstractC272018e.A09(null, 49336);
        this.A0T = c6w7;
        C6W8 c6w8 = (C6W8) AbstractC272018e.A09(null, 49337);
        this.A0S = c6w8;
        C271918d c271918d2 = new C271918d((InterfaceC76673fl) null, 49350);
        this.A0J = c271918d2;
        C6W9 c6w9 = (C6W9) AbstractC272018e.A09(null, 49338);
        this.A0n = c6w9;
        C271918d c271918d3 = new C271918d((InterfaceC76673fl) null, 49351);
        this.A0K = c271918d3;
        C271918d c271918d4 = new C271918d((InterfaceC76673fl) null, 49352);
        this.A0L = c271918d4;
        C271918d c271918d5 = new C271918d((InterfaceC76673fl) null, 49354);
        this.A0N = c271918d5;
        C6WA c6wa = (C6WA) AbstractC272018e.A09(null, 49339);
        this.A0o = c6wa;
        C271918d c271918d6 = new C271918d((InterfaceC76673fl) null, 169);
        C6WB c6wb = (C6WB) AbstractC272018e.A09(null, 49340);
        this.A0m = c6wb;
        C6WC c6wc = (C6WC) AbstractC272018e.A09(null, 49341);
        this.A0e = c6wc;
        C6WF c6wf = (C6WF) AbstractC272018e.A09(null, 49342);
        this.A0c = c6wf;
        C271918d c271918d7 = new C271918d((InterfaceC76673fl) null, 49349);
        this.A0H = c271918d7;
        C271918d c271918d8 = new C271918d((InterfaceC76673fl) null, 49348);
        this.A0G = c271918d8;
        C6WG c6wg = (C6WG) AbstractC272018e.A09(null, 49343);
        this.A0Y = c6wg;
        C6WH c6wh = (C6WH) AbstractC272018e.A09(null, 49344);
        this.A0a = c6wh;
        C6WI c6wi = (C6WI) AbstractC272018e.A09(null, 49345);
        this.A0Z = c6wi;
        C6WJ c6wj = (C6WJ) AbstractC272018e.A09(null, 49346);
        this.A0d = c6wj;
        this.A0F = new C271918d((InterfaceC76673fl) null, 65696);
        C271918d c271918d9 = new C271918d((InterfaceC76673fl) null, 49353);
        this.A0M = c271918d9;
        C271918d c271918d10 = new C271918d((InterfaceC76673fl) null, 49355);
        this.A0D = c45u.BBz();
        Object objA09 = AbstractC272018e.A09(null, 66026);
        UserKey userKey = (UserKey) AbstractC272018e.A09(null, 66271);
        this.A0i = new HTV(objA09, this, 3);
        this.A0q = new HTV(objA09, this, 4);
        C6W6 c6w6A04 = ((C186188pa) c271918d6.get()).A04((Context) AbstractC272018e.A09(null, 66026), "OUT_OF_STOCK");
        this.A0O = c6w6A04;
        C6W6 c6w6A042 = ((C186188pa) c271918d6.get()).A04((Context) AbstractC272018e.A09(null, 66026), "IN_STOCK");
        this.A0P = c6w6A042;
        C6W6 c6w6A043 = ((C186188pa) c271918d6.get()).A04((Context) AbstractC272018e.A09(null, 66026), "PENDING");
        this.A0Q = c6w6A043;
        String str2 = null;
        this.A0R = ((C186188pa) c271918d6.get()).A04((Context) AbstractC272018e.A09(null, 66026), "OUT_OF_STOCK");
        if (userKey != null && userKey.type == EnumC27841Bf.FACEBOOK && (str = userKey.f3830id) != null) {
            str2 = str;
        }
        this.A0h = str2;
        c135266Vw.A03 = str2;
        c6w1.A03 = str2;
        ((C7LA) c6w2).A05 = str2;
        ((C7LA) c6w3).A05 = str2;
        ((C7LA) c6w32).A05 = str2;
        c6w5.A00 = c135266Vw;
        c6w7.A00 = c6w1;
        c6w8.A00 = c6w2;
        ((C6WK) c271918d.get()).A03(ImmutableSet.A07(c271918d8.get(), c6w8, c6w5, c6w7, c271918d7.get(), c6wb, c6w9, (InterfaceC164787ml) c271918d2.get(), c6w6A04, c6w6A042, c6w6A043, (InterfaceC164787ml) c271918d3.get(), (InterfaceC164787ml) c271918d4.get(), (InterfaceC164787ml) c271918d9.get(), c6w2, c6w3, c6wg, c6wf, c6wi, c6wh, c6w4, c6wj, c6wc, c135266Vw, c6w1, c6wa, (InterfaceC164787ml) c271918d5.get(), (InterfaceC164787ml) c271918d10.get()));
    }

    private AbstractC1518678r A00(String str) {
        boolean zEqualsIgnoreCase = str.equalsIgnoreCase("OUT_OF_STOCK");
        if (zEqualsIgnoreCase && C18N.A1X(C1CO.A08(), 36311723694689937L) && AbstractC42030JuA.A08(this.A04)) {
            return this.A0U;
        }
        if (zEqualsIgnoreCase) {
            return this.A0S;
        }
        C6W6 c6w6 = this.A0O;
        c6w6.A01 = str;
        return c6w6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:285:0x0167, code lost:
    
        if (r1 != false) goto L273;
     */
    /* JADX WARN: Removed duplicated region for block: B:238:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x00ba A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x028b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static IVV A01(FbUserSession fbUserSession, C41681s6 c41681s6, C135236Vt c135236Vt) {
        String strA0m;
        boolean z;
        boolean z2;
        AbstractC1518678r abstractC1518678r;
        List listSubList;
        C58462jc c58462jc;
        MarketplaceThreadData marketplaceThreadData;
        InterfaceC164787ml[] interfaceC164787mlArr;
        boolean z3;
        AbstractC1518678r abstractC1518678r2;
        MarketplaceThreadData marketplaceThreadData2;
        InterfaceC164787ml[] interfaceC164787mlArr2;
        MarketplaceThreadData marketplaceThreadData3;
        String strA00;
        MarketplaceThreadData marketplaceThreadData4;
        String str;
        MarketplaceThreadUserData marketplaceThreadUserData;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36312715833513517L);
        boolean zAc42 = mobileConfigUnsafeContext.Ac4(2342155725047338542L);
        boolean z4 = false;
        C58462jc c58462jc2 = c135236Vt.A04;
        if (c58462jc2 == null || (strA0m = c58462jc2.A0m()) == null) {
            strA0m = null;
        }
        if (zAc4) {
            C0M4 c0m4 = c135236Vt.A0I;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) ((C6WK) c0m4.get()).A04);
            interfaceC164787mlArr = new InterfaceC164787ml[immutableListCopyOf.size()];
            immutableListCopyOf.toArray(interfaceC164787mlArr);
            ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) ((C6WK) c0m4.get()).A05);
            interfaceC164787mlArr2 = new InterfaceC164787ml[immutableListCopyOf2.size()];
            immutableListCopyOf2.toArray(interfaceC164787mlArr2);
        } else {
            C58462jc c58462jc3 = c135236Vt.A04;
            if ((c58462jc3 == null || !c58462jc3.getBooleanValue(-1146283270)) && !c135236Vt.A07()) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                ThreadSummary threadSummary = c135236Vt.A08;
                String str2 = c135236Vt.A0h;
                boolean zA00 = AbstractC157357Zr.A00(threadSummary, str2);
                boolean zA01 = AbstractC157357Zr.A01(threadSummary, str2);
                if (threadSummary == null || (marketplaceThreadData = threadSummary.A0l) == null) {
                    z = false;
                    C58462jc c58462jc4 = c135236Vt.A05;
                    C58462jc c58462jcA0y = c58462jc4 == null ? c58462jc4.A0y() : null;
                    boolean zA08 = A08(c58462jcA0y);
                    if (!zA01) {
                        boolean z5 = zA08;
                        if (!zA00 || z) {
                            z2 = false;
                            if (z5) {
                                if (z2) {
                                    abstractC1518678r = c135236Vt.A0W;
                                }
                                if (zA00 && c58462jcA0y != null && c58462jcA0y.getBooleanValue(39050024) && (c58462jc = c135236Vt.A04) != null && c58462jc.getBooleanValue(-560137149)) {
                                    arrayListA0t.add(c135236Vt.A0e);
                                }
                                if (zA01) {
                                    boolean zA07 = AbstractC42030JuA.A07(c135236Vt.A04);
                                    boolean zA1X = C18N.A1X(C1CO.A08(), 36311100928101098L);
                                    Object objA03 = c135236Vt.A03();
                                    if (zA07) {
                                        c135236Vt.A06(arrayListA0t);
                                        if (objA03 != null) {
                                            arrayListA0t.add(0, objA03);
                                        }
                                        C58462jc c58462jc5 = c135236Vt.A05;
                                        if (AbstractC42030JuA.A06(c58462jc5)) {
                                            if (zA1X) {
                                                if (C18N.A1X(C1CO.A08(), 36311100928428780L)) {
                                                    arrayListA0t.add(0, c135236Vt.A0L.get());
                                                }
                                                objA03 = c135236Vt.A0J.get();
                                                arrayListA0t.add(0, objA03);
                                            }
                                            c135236Vt.A05(c58462jc5, c135236Vt.A04, c135236Vt.A08, arrayListA0t, zA01);
                                        }
                                    } else if (zA1X) {
                                        if (objA03 != null) {
                                            arrayListA0t.add(0, objA03);
                                        }
                                        c135236Vt.A06(arrayListA0t);
                                        objA03 = c135236Vt.A0J.get();
                                        arrayListA0t.add(0, objA03);
                                    } else {
                                        c135236Vt.A06(arrayListA0t);
                                        if (objA03 != null) {
                                            arrayListA0t.add(0, objA03);
                                        }
                                    }
                                }
                                arrayListA0t.add(c135236Vt.A0d);
                                listSubList = arrayListA0t.subList(0, Math.min(2, arrayListA0t.size()));
                            } else {
                                abstractC1518678r = c135236Vt.A0V;
                            }
                            arrayListA0t.add(abstractC1518678r);
                            if (zA00) {
                                arrayListA0t.add(c135236Vt.A0e);
                            }
                            if (zA01) {
                            }
                            arrayListA0t.add(c135236Vt.A0d);
                            listSubList = arrayListA0t.subList(0, Math.min(2, arrayListA0t.size()));
                        } else {
                            z2 = true;
                            if (!zA08) {
                            }
                            if (z5) {
                            }
                            arrayListA0t.add(abstractC1518678r);
                            if (zA00) {
                            }
                            if (zA01) {
                            }
                            arrayListA0t.add(c135236Vt.A0d);
                            listSubList = arrayListA0t.subList(0, Math.min(2, arrayListA0t.size()));
                        }
                    }
                } else {
                    z = true;
                    if (!marketplaceThreadData.A0A) {
                    }
                    C58462jc c58462jc42 = c135236Vt.A05;
                    if (c58462jc42 == null) {
                    }
                    boolean zA082 = A08(c58462jcA0y);
                    if (!zA01) {
                    }
                }
            } else {
                listSubList = AnonymousClass001.A0t();
            }
            interfaceC164787mlArr = new InterfaceC164787ml[listSubList.size()];
            listSubList.toArray(interfaceC164787mlArr);
            C58462jc c58462jc6 = c135236Vt.A04;
            if ((c58462jc6 == null || !c58462jc6.getBooleanValue(-1146283270)) && !c135236Vt.A07()) {
                boolean z6 = false;
                if (C18N.A1X(C1CO.A08(), 36311105219857152L)) {
                    ThreadSummary threadSummary2 = c135236Vt.A08;
                    String str3 = c135236Vt.A0h;
                    boolean zA012 = AbstractC157357Zr.A01(threadSummary2, str3);
                    boolean zA002 = AbstractC157357Zr.A00(threadSummary2, str3);
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    C58462jc c58462jc7 = c135236Vt.A05;
                    C58462jc c58462jcA0y2 = c58462jc7 != null ? c58462jc7.A0y() : null;
                    arrayListA0t2.add(c135236Vt.A0d);
                    boolean zA083 = A08(c58462jcA0y2);
                    if (zA012 && zA083) {
                        z6 = true;
                    }
                    ThreadSummary threadSummary3 = c135236Vt.A08;
                    if (threadSummary3 == null || (marketplaceThreadData3 = threadSummary3.A0l) == null) {
                        z3 = false;
                        if (z6) {
                            if (zA002) {
                                if ((threadSummary3 == null || (marketplaceThreadData2 = threadSummary3.A0l) == null || !marketplaceThreadData2.A0A) && zA083) {
                                    arrayListA0t2.add(c135236Vt.A0W);
                                }
                                if (z3) {
                                    abstractC1518678r2 = c135236Vt.A0a;
                                    arrayListA0t2.add(abstractC1518678r2);
                                }
                            }
                            c135236Vt.A05(c135236Vt.A05, c135236Vt.A04, threadSummary3, arrayListA0t2, zA012);
                            if (zA012) {
                            }
                            arrayListA0t2.add(c135236Vt.A0M.get());
                            interfaceC164787mlArr2 = new InterfaceC164787ml[arrayListA0t2.size()];
                            arrayListA0t2.toArray(interfaceC164787mlArr2);
                        } else {
                            arrayListA0t2.add(c135236Vt.A0V);
                            if (z3) {
                                abstractC1518678r2 = c135236Vt.A0Y;
                                arrayListA0t2.add(abstractC1518678r2);
                            }
                            c135236Vt.A05(c135236Vt.A05, c135236Vt.A04, threadSummary3, arrayListA0t2, zA012);
                            if (zA012) {
                                C58462jc c58462jc8 = c135236Vt.A04;
                                if (c58462jc8 != null) {
                                    if (c58462jc8.getBooleanValue(731566377) && C18N.A1X(C1CO.A08(), 36311483176520936L)) {
                                        arrayListA0t2.add(c135236Vt.A00("PENDING"));
                                    }
                                    if (c135236Vt.A04.getBooleanValue(-2111595429)) {
                                        arrayListA0t2.add(c135236Vt.A00("IN_STOCK"));
                                    }
                                    if (c135236Vt.A04.getBooleanValue(997081158)) {
                                        arrayListA0t2.add(c135236Vt.A00("OUT_OF_STOCK"));
                                    }
                                }
                                C6W4 c6w4A03 = c135236Vt.A03();
                                if (c6w4A03 != null) {
                                    arrayListA0t2.add(c6w4A03);
                                }
                                if (C18N.A1X(C1CO.A08(), 36311100928101098L)) {
                                    arrayListA0t2.add(c135236Vt.A0J.get());
                                    if (AbstractC42030JuA.A06(c135236Vt.A05) && C18N.A1X(C1CO.A08(), 36311100928494317L)) {
                                        arrayListA0t2.add(c135236Vt.A0L.get());
                                    }
                                }
                            }
                            arrayListA0t2.add(c135236Vt.A0M.get());
                            interfaceC164787mlArr2 = new InterfaceC164787ml[arrayListA0t2.size()];
                            arrayListA0t2.toArray(interfaceC164787mlArr2);
                        }
                    } else {
                        z3 = true;
                        if (!marketplaceThreadData3.A06) {
                        }
                        if (z6) {
                        }
                    }
                } else {
                    interfaceC164787mlArr2 = new InterfaceC164787ml[0];
                }
            } else {
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                boolean zA013 = AbstractC157357Zr.A01(c135236Vt.A08, c135236Vt.A0h);
                String strA03 = AbstractC42030JuA.A03(c135236Vt.A05);
                if (zA013 && ("BUY_SELL_GROUPS".equals(strA03) || "MARKETPLACE_TAB".equals(strA03))) {
                    c135236Vt.A06(arrayListA0t3);
                }
                interfaceC164787mlArr2 = new InterfaceC164787ml[arrayListA0t3.size()];
                arrayListA0t3.toArray(interfaceC164787mlArr2);
            }
        }
        C135256Vv c135256Vv = c135236Vt.A0p;
        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
        for (InterfaceC164787ml interfaceC164787ml : interfaceC164787mlArr) {
            arrayListA0t4.add(((AbstractC1518678r) interfaceC164787ml).A03);
        }
        ThreadSummary threadSummary4 = c135236Vt.A08;
        String str4 = null;
        if (threadSummary4 != null && (marketplaceThreadData4 = threadSummary4.A0l) != null && (str = c135236Vt.A0h) != null && ((AbstractC157357Zr.A01(threadSummary4, str) && (marketplaceThreadUserData = marketplaceThreadData4.A00) != null) || (AbstractC157357Zr.A00(threadSummary4, str) && (marketplaceThreadUserData = marketplaceThreadData4.A01) != null))) {
            str4 = marketplaceThreadUserData.A08;
        }
        C273418w c273418w = c135256Vv.A00;
        C1NF c1nf = (C1NF) C273418w.A03(c273418w);
        C1OD c1od = C1OD.A02;
        C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, "marketplace_impression");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("uiComponent", "messenger_banner");
            c62112rgA00.A7f("surface", "messenger_thread_view");
            c62112rgA00.A6X("productItemID", strA0m != null ? C18O.A0c(strA0m) : null);
            Long lA0c = str4 != null ? C18O.A0c(str4) : null;
            String strA002 = ECE.A00(17);
            c62112rgA00.A6X(strA002, lA0c);
            String strA003 = AbstractC22351AkC.A00(2);
            c62112rgA00.A7f(strA003, AbstractC55752eO.A00);
            c62112rgA00.Beo();
            Iterator it = arrayListA0t4.iterator();
            int i = 0;
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                C62112rg c62112rgA0K = AbstractC93734aB.A0K(c1od, C273418w.A03(c273418w), "marketplace_impression");
                c62112rgA0K.isSampled();
                String str5 = i != 0 ? i != 1 ? "messenger_banner" : "messenger_banner_secondary_button" : "messenger_banner_primary_button";
                try {
                    strA00 = AbstractC155967Ti.A00(strA0h);
                } catch (IllegalArgumentException e) {
                    C18960nH.A0K("MarketplaceStructuredLogger", "Invalid logging UI component: %s", e, strA0h);
                    strA00 = XplatRemoteAsset.UNKNOWN;
                }
                c62112rgA0K.A7f("uiComponent", strA00);
                c62112rgA0K.A7f("referralUIComponent", str5);
                c62112rgA0K.A7f("surface", "messenger_thread_view");
                c62112rgA0K.A6X("productItemID", strA0m != null ? C18O.A0c(strA0m) : null);
                c62112rgA0K.A6X(strA002, str4 != null ? C18O.A0c(str4) : null);
                c62112rgA0K.A7f(strA003, AbstractC55752eO.A00);
                c62112rgA0K.Beo();
                i++;
            }
        }
        IVV ivv = new IVV();
        C154507Jn c154507Jn = new C154507Jn(ivv, c41681s6, 0, 0);
        String[] strArr = {"actions", "fbUserSession", "isCollapsed", "threadViewTheme", "viewerId"};
        c154507Jn.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c154507Jn.A02 = bitSetA1D;
        c154507Jn.A01 = ivv;
        c154507Jn.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ivv.A00 = fbUserSession;
        bitSetA1D.set(1);
        if (c135236Vt.A0B && c135236Vt.A0A) {
            z4 = true;
        }
        ivv.A07 = z4;
        bitSetA1D.set(2);
        ivv.A08 = interfaceC164787mlArr;
        bitSetA1D.set(0);
        ivv.A06 = zAc42;
        ivv.A05 = c135236Vt.A0h;
        bitSetA1D.set(4);
        ivv.A04 = c135236Vt.A0d;
        ivv.A09 = interfaceC164787mlArr2;
        ivv.A01 = c135236Vt.A04;
        ivv.A02 = c135236Vt.A05;
        ivv.A03 = c135236Vt.A07;
        bitSetA1D.set(3);
        AbstractC88894Cm.A04(bitSetA1D, strArr);
        c154507Jn.A0D();
        return c154507Jn.A01;
    }

    /* JADX WARN: Finally extract failed */
    private synchronized C7SZ A02(FbUserSession fbUserSession) {
        C7SZ c7sz;
        c7sz = this.A0E;
        if (c7sz == null) {
            C186188pa c186188pa = this.A0k;
            Context context = (Context) AbstractC272018e.A09(this.A0D, 66026);
            AbstractC272018e.A0F(c186188pa);
            try {
                c7sz = new C7SZ();
                c7sz.A04 = C271818c.A00(16421);
                c7sz.A06 = new KJG(c7sz, 0);
                c7sz.A07 = new KJG(c7sz, 1);
                c7sz.A01 = fbUserSession;
                c7sz.A00 = context;
                c7sz.A02 = (C95214d3) AbstractC272018e.A07(context, 49455);
                c7sz.A05 = this;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                this.A0E = c7sz;
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
        return c7sz;
    }

    private C6W4 A03() {
        if (this.A01 == null) {
            return null;
        }
        C58462jc c58462jc = (C58462jc) AbstractC93764aE.A0B(C0CW.A01.A00(this.A05), 1).A00;
        if (A08(c58462jc) && c58462jc != null && c58462jc.getBooleanValue(1531044574) && C18N.A1X(C1CO.A08(), 36311100927380193L)) {
            return this.A0b;
        }
        return null;
    }

    private void A04(FbUserSession fbUserSession) {
        this.A04 = null;
        this.A05 = null;
        if (this.A0C) {
            this.A0C = false;
            C7SZ c7szA02 = A02(fbUserSession);
            C118805ie c118805ie = c7szA02.A03;
            if (c118805ie != null) {
                c118805ie.A00();
                c7szA02.A03 = null;
            }
            c7szA02.A02.A0C();
        }
        if (this.A02 == null || this.A03 == null) {
            return;
        }
        InterfaceC12750aj interfaceC12750aj = this.A0i;
        ((AbstractC62972t5) interfaceC12750aj.get()).A01("rate_buyer_action", this.A02);
        ((AbstractC62972t5) interfaceC12750aj.get()).A01("rate_seller_action", this.A03);
    }

    private void A05(C58462jc c58462jc, C58462jc c58462jc2, ThreadSummary threadSummary, List list, boolean z) {
        MarketplaceThreadData marketplaceThreadData;
        C58462jc c58462jcA0y;
        if (!z || threadSummary == null || (marketplaceThreadData = threadSummary.A0l) == null || !marketplaceThreadData.A09) {
            return;
        }
        if ((c58462jc == null || (c58462jcA0y = c58462jc.A0y()) == null || !c58462jcA0y.getBooleanValue(-2107392789)) && AbstractC42030JuA.A07(c58462jc2)) {
            list.add(0, this.A0K.get());
        }
    }

    private void A06(List list) {
        String str;
        C58462jc c58462jc = this.A04;
        if (c58462jc != null) {
            if (c58462jc.getBooleanValue(-2111595429)) {
                str = "IN_STOCK";
            } else if (!c58462jc.getBooleanValue(997081158)) {
                return;
            } else {
                str = "OUT_OF_STOCK";
            }
            list.add(0, A00(str));
        }
    }

    private boolean A07() {
        String strA03 = AbstractC42030JuA.A03(this.A05);
        return ("BUY_SELL_GROUPS".equals(strA03) || "MARKETPLACE_TAB".equals(strA03)) && this.A01 != null && C18N.A1X(C1CO.A08(), 36311143874497307L);
    }

    public static boolean A08(C58462jc c58462jc) {
        TreeJNI treeJNIA0L;
        return (c58462jc == null || (treeJNIA0L = c58462jc.A0L(-316248209, C58462jc.class, 66669804)) == null || !treeJNIA0L.getBooleanValue(375518257)) ? false : true;
    }

    public void A09(FbUserSession fbUserSession) {
        MarketplaceThreadData marketplaceThreadData;
        ThreadSummary threadSummary = this.A08;
        if (threadSummary == null || (marketplaceThreadData = threadSummary.A0l) == null || marketplaceThreadData.A05 == null || (this.A0j.A0I() && !this.A0A)) {
            super.A00.A05(this);
            A04(fbUserSession);
            return;
        }
        super.A00.A09(this);
        this.A0C = true;
        C7SZ c7szA02 = A02(fbUserSession);
        ThreadSummary threadSummary2 = this.A08;
        Preconditions.checkNotNull(threadSummary2);
        MarketplaceThreadData marketplaceThreadData2 = threadSummary2.A0l;
        String str = marketplaceThreadData2.A05;
        C118805ie c118805ie = c7szA02.A03;
        if (c118805ie != null) {
            c118805ie.A00();
            c7szA02.A03 = null;
        }
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "for_sale_item_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
        c7szA02.A03 = ((LAK) C1C7.A04(fbUserSession, 131277)).A00(C18O.A0F(graphQlQueryParamSetA0U, new C85253y2(C153917He.class, "MarketplaceBannerForSaleItemSubscription", "for_sale_item_update_subscribe", 892029863, 3125119888L, 3125119888L)), null, new KJG(c7szA02, 2));
        c7szA02.A02.A0C();
        C64352vo c64352vo = new C64352vo(54);
        String str2 = marketplaceThreadData2.A05;
        c64352vo.A0A(str2, "messageable_item_id");
        C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
        C64352vo c64352vo2 = new C64352vo(53);
        long jA0w = threadSummary2.A0i.A0w();
        c64352vo2.A0A(String.valueOf(jA0w), "message_thread_id");
        C84793wt c84793wtA002 = C84793wt.A00(c64352vo2);
        C95214d3 c95214d3 = c7szA02.A02;
        String strA0Z = AbstractC10760Rg.A0Z("item:", str2);
        C4LW c4lw = c7szA02.A06;
        c4lw.getClass();
        C44823L7f c44823L7f = new C44823L7f(c4lw, 3);
        C63942v2 c63942v2 = new C63942v2(c4lw, 1);
        C0M4 c0m4 = c7szA02.A04;
        c95214d3.A09(fbUserSession, c63942v2, c44823L7f, c84793wtA00, strA0Z, (Executor) c0m4.get());
        String strA0W = AbstractC10760Rg.A0W("thread:", jA0w);
        C4LW c4lw2 = c7szA02.A07;
        c4lw2.getClass();
        c95214d3.A09(fbUserSession, new C63942v2(c4lw2, 1), new C44823L7f(c4lw2, 3), c84793wtA002, strA0W, (Executor) c0m4.get());
        this.A02 = new C42355K4j(fbUserSession, this, 0);
        this.A03 = new C42355K4j(fbUserSession, this, 1);
        InterfaceC12750aj interfaceC12750aj = this.A0i;
        ((AbstractC62972t5) interfaceC12750aj.get()).A00("rate_buyer_action", this.A02);
        ((AbstractC62972t5) interfaceC12750aj.get()).A00("rate_seller_action", this.A03);
    }

    @Override // p000X.AnonymousClass482
    public View BNq(ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        C41681s6 c41681s6 = new C41681s6(context);
        String strA0e = C18O.A0e();
        ((C6WP) this.A0L.get()).A02 = strA0e;
        ((C6WN) this.A0J.get()).A03 = strA0e;
        FbUserSession fbUserSession = this.A01;
        LithoView lithoViewA04 = LithoView.A04(new C41681s6(context), ComponentTree.A01(fbUserSession != null ? A01(fbUserSession, c41681s6, this) : null, c41681s6).A00());
        this.A06 = lithoViewA04;
        return lithoViewA04;
    }

    @Override // p000X.C4LP, p000X.AnonymousClass482
    public boolean BWh() {
        return true;
    }

    @Override // p000X.C4LP, p000X.AnonymousClass482
    public void onPause() {
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession != null) {
            A04(fbUserSession);
        }
    }

    @Override // p000X.C4LP, p000X.AnonymousClass482
    public void onResume() {
        this.A0B = ((C131596Hk) this.A0q.get()).A04;
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession != null) {
            A09(fbUserSession);
        }
    }
}
