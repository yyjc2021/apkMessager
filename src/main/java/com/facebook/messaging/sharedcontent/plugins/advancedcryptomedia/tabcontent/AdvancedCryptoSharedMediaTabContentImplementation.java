package com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.tabcontent;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import p000X.A4c;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC187088rA;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22363AkO;
import p000X.AbstractC26512Cel;
import p000X.AbstractC26654ChO;
import p000X.AbstractC29061Hl;
import p000X.AbstractC89334Eq;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.BZU;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C109115Ag;
import p000X.C109135Ai;
import p000X.C109155Ak;
import p000X.C109175Am;
import p000X.C109195Ao;
import p000X.C113945We;
import p000X.C123075qq;
import p000X.C1738789y;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C4;
import p000X.C1CO;
import p000X.C1GB;
import p000X.C21n;
import p000X.C22371AkX;
import p000X.C22388Ako;
import p000X.C22395Akv;
import p000X.C22430AlU;
import p000X.C22475AmF;
import p000X.C22605AoO;
import p000X.C22732Aqe;
import p000X.C22A;
import p000X.C24135Bau;
import p000X.C24282BdH;
import p000X.C24550Bhb;
import p000X.C24750yX;
import p000X.C25388Bvo;
import p000X.C26513Cem;
import p000X.C27003CnF;
import p000X.C27005CnH;
import p000X.C27006CnI;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C27465CvZ;
import p000X.C27859DAp;
import p000X.C27991DHn;
import p000X.C28265DSl;
import p000X.C29975E3q;
import p000X.C31881Euy;
import p000X.C32014Exa;
import p000X.C37991kY;
import p000X.C41681s6;
import p000X.C462121l;
import p000X.C52082Sn;
import p000X.C5Q4;
import p000X.C5WZ;
import p000X.CJ6;
import p000X.CZT;
import p000X.Cy5;
import p000X.DGL;
import p000X.ECS;
import p000X.EnumC25958CLe;
import p000X.InterfaceC164647mX;
import p000X.InterfaceC30150EAk;
import p000X.SK6;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class AdvancedCryptoSharedMediaTabContentImplementation {
    public static final EnumC25958CLe A0l = EnumC25958CLe.A04;
    public View A00;
    public C0X0 A01;
    public AbstractC89334Eq A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C41681s6 A0A;
    public C52082Sn A0B;
    public C27859DAp A0C;
    public ThreadKey A0D;
    public InterfaceC30150EAk A0E;
    public Cy5 A0F;
    public C27465CvZ A0G;
    public C26513Cem A0H;
    public CZT A0I;
    public C27005CnH A0J;
    public C27006CnI A0K;
    public User A0L;
    public Boolean A0M;
    public Boolean A0N;
    public Long A0O;
    public Long A0P;
    public Long A0Q;
    public Set A0R;
    public Set A0S;
    public C0K4 A0T;
    public C0K4 A0U;
    public C0K4 A0V;
    public C0K4 A0W;
    public C0K4 A0X;
    public C0K4 A0Y;
    public C0K4 A0Z;
    public C0K4 A0a;
    public C0K4 A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r12v5, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r5v5, types: [X.1GB, X.Bau] */
    /* JADX WARN: Type inference failed for: r5v7, types: [X.1GB, X.BdH] */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.google.common.collect.ImmutableList$Builder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C1GB A00(AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation, MigColorScheme migColorScheme) {
        C1GB c1gbA2N;
        ThreadSummary threadSummary;
        ThreadSummary threadSummary2;
        C24550Bhb c24550Bhb;
        ?? A0t;
        Set set;
        CJ6 cj6;
        boolean z;
        C27859DAp c27859DAp = advancedCryptoSharedMediaTabContentImplementation.A0C;
        MutableLiveData mutableLiveData = c27859DAp.A08;
        if (mutableLiveData.mObservers.A00 > 0) {
            ?? Builder = ImmutableList.builder();
            SK6 sk6 = (SK6) mutableLiveData.getValue();
            A4c a4c = AbstractC26654ChO.A00;
            FbUserSession fbUserSession = advancedCryptoSharedMediaTabContentImplementation.A03;
            ArrayList arrayListA02 = a4c.A02(fbUserSession, advancedCryptoSharedMediaTabContentImplementation.A0D, C18P.A1Z(advancedCryptoSharedMediaTabContentImplementation.A0V) ? advancedCryptoSharedMediaTabContentImplementation.A0C.A0F : null, sk6, (C123075qq) C273418w.A0D(advancedCryptoSharedMediaTabContentImplementation.A09), advancedCryptoSharedMediaTabContentImplementation.A0Q);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = arrayListA02.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) next;
                if (interfaceC164647mX instanceof C5WZ) {
                    Photo photo = (Photo) AbstractC12100Xa.A0a(((C5WZ) interfaceC164647mX).A01, 0);
                    if (photo != null) {
                        z = photo.A0K;
                        if (z) {
                            arrayListA0t.add(next);
                        }
                    } else {
                        arrayListA0t.add(next);
                    }
                } else if (interfaceC164647mX instanceof C113945We) {
                    z = ((C113945We) interfaceC164647mX).A00.A0I;
                    if (z) {
                    }
                } else {
                    arrayListA0t.add(next);
                }
            }
            if (advancedCryptoSharedMediaTabContentImplementation.A0k) {
                if (advancedCryptoSharedMediaTabContentImplementation.A0c) {
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    Iterator it2 = arrayListA0t.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        if (next2 instanceof C5WZ) {
                            set = advancedCryptoSharedMediaTabContentImplementation.A0R;
                            if (set.isEmpty()) {
                                arrayListA0t2.add(next2);
                            } else {
                                cj6 = CJ6.A02;
                                if (!set.contains(cj6)) {
                                    arrayListA0t2.add(next2);
                                }
                            }
                        } else if (next2 instanceof C113945We) {
                            set = advancedCryptoSharedMediaTabContentImplementation.A0R;
                            if (set.isEmpty()) {
                                arrayListA0t2.add(next2);
                            } else {
                                cj6 = CJ6.A03;
                                if (!set.contains(cj6)) {
                                }
                            }
                        }
                    }
                    arrayListA0t = arrayListA0t2;
                }
                if (advancedCryptoSharedMediaTabContentImplementation.A0d) {
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    for (Object obj : arrayListA0t) {
                        InterfaceC164647mX interfaceC164647mX2 = (InterfaceC164647mX) obj;
                        if (advancedCryptoSharedMediaTabContentImplementation.A0S.isEmpty() || advancedCryptoSharedMediaTabContentImplementation.A0S.contains(((AbstractC187088rA) interfaceC164647mX2).A05.A06)) {
                            arrayListA0t3.add(obj);
                        }
                    }
                    arrayListA0t = arrayListA0t3;
                }
            }
            C273418w.A0G(advancedCryptoSharedMediaTabContentImplementation.A05);
            C41681s6 c41681s6 = advancedCryptoSharedMediaTabContentImplementation.A0A;
            AbstractC165607oQ.A1O(c41681s6);
            C27005CnH c27005CnH = advancedCryptoSharedMediaTabContentImplementation.A0J;
            C24750yX.A0G(c27005CnH, 3);
            if (arrayListA0t.isEmpty()) {
                A0t = C17700kr.A00;
            } else {
                int size = ((arrayListA0t.size() + 3) - 1) / 3;
                A0t = AnonymousClass001.A0t();
                for (int i = 0; i < size; i++) {
                    C27003CnF c27003CnF = new C27003CnF(c27005CnH);
                    C109115Ag c109115Ag = new C109115Ag();
                    c109115Ag.A02 = 688324599 + i;
                    c109115Ag.A04 = arrayListA0t;
                    c109115Ag.A03 = c27003CnF;
                    c109115Ag.A00 = i * 3;
                    c109115Ag.A01 = 3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A0t.add(c109115Ag);
                }
            }
            Builder.addAll(A0t);
            if (!C18P.A1Z(advancedCryptoSharedMediaTabContentImplementation.A0a) && advancedCryptoSharedMediaTabContentImplementation.A0j) {
                Builder.add(new C109195Ao(migColorScheme));
            }
            if (C18P.A1Z(advancedCryptoSharedMediaTabContentImplementation.A0a)) {
                C27859DAp c27859DAp2 = advancedCryptoSharedMediaTabContentImplementation.A0C;
                if (c27859DAp2.A0K) {
                    String str = c27859DAp2.A0I;
                    C22605AoO c22605AoOA01 = C22605AoO.A01(advancedCryptoSharedMediaTabContentImplementation, 28);
                    C109155Ak c109155Ak = new C109155Ak();
                    c109155Ak.A00 = str;
                    c109155Ak.A01 = c22605AoOA01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Builder.add(c109155Ak);
                    Builder.add(new C109195Ao(migColorScheme));
                }
            }
            if (!C18P.A1Z(advancedCryptoSharedMediaTabContentImplementation.A0a) && advancedCryptoSharedMediaTabContentImplementation.A0i && !C18P.A1Z(advancedCryptoSharedMediaTabContentImplementation.A0V)) {
                CharSequence charSequenceA0K = c41681s6.A0K(2132033080);
                C27006CnI c27006CnI = advancedCryptoSharedMediaTabContentImplementation.A0K;
                AbstractC22360AkL.A1N(fbUserSession, c27006CnI);
                C109135Ai c109135Ai = new C109135Ai();
                c109135Ai.A00 = fbUserSession;
                c109135Ai.A02 = migColorScheme;
                c109135Ai.A03 = charSequenceA0K;
                c109135Ai.A01 = c27006CnI;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Builder.add(c109135Ai);
            }
            ImmutableList immutableListA01 = C1C4.A01(Builder);
            boolean z2 = C18P.A1Z(advancedCryptoSharedMediaTabContentImplementation.A0a) ? c27859DAp.A0K : advancedCryptoSharedMediaTabContentImplementation.A0j;
            if (immutableListA01.isEmpty() && !z2) {
                C21n c21nA01 = ((C462121l) C272118f.A01(67915)).A01();
                if (c21nA01 != null) {
                    FbUserSession fbUserSession2 = advancedCryptoSharedMediaTabContentImplementation.A03;
                    if (A04(c21nA01)) {
                        C24750yX.A0G(fbUserSession2, 1);
                        ?? c24282BdH = new C24282BdH();
                        c24282BdH.A01 = fbUserSession2;
                        c24282BdH.A00 = c21nA01;
                        c24282BdH.A02 = migColorScheme;
                        c24550Bhb = c24282BdH;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c24550Bhb;
                }
                Set set2 = advancedCryptoSharedMediaTabContentImplementation.A0R;
                if (!set2.isEmpty() && advancedCryptoSharedMediaTabContentImplementation.A0k && advancedCryptoSharedMediaTabContentImplementation.A0c) {
                    ?? c24135Bau = new C24135Bau();
                    c24135Bau.A00 = migColorScheme;
                    c24135Bau.A01 = set2;
                    c24550Bhb = c24135Bau;
                } else if (!advancedCryptoSharedMediaTabContentImplementation.A0i || C18P.A1Z(advancedCryptoSharedMediaTabContentImplementation.A0V)) {
                    C41681s6 c41681s62 = advancedCryptoSharedMediaTabContentImplementation.A0A;
                    BZU bzuA05 = C25388Bvo.A05(c41681s62);
                    bzuA05.A2Q(advancedCryptoSharedMediaTabContentImplementation.A03);
                    bzuA05.A2P(2132029158);
                    Context contextA00 = C41681s6.A00(c41681s62);
                    User user = advancedCryptoSharedMediaTabContentImplementation.A0L;
                    ThreadKey threadKey = advancedCryptoSharedMediaTabContentImplementation.A0D;
                    C27859DAp c27859DAp3 = advancedCryptoSharedMediaTabContentImplementation.A0C;
                    ThreadSummaryDataModel threadSummaryDataModelA00 = C27859DAp.A00(c27859DAp3);
                    ThreadCustomization threadCustomizationBIp = (threadSummaryDataModelA00 == null || (threadSummary = threadSummaryDataModelA00.A00) == null) ? null : threadSummary.BIp();
                    C37991kY c37991kY = (C37991kY) C273418w.A0D(advancedCryptoSharedMediaTabContentImplementation.A06);
                    ThreadSummaryDataModel threadSummaryDataModelA002 = C27859DAp.A00(c27859DAp3);
                    bzuA05.A2S(AbstractC26512Cel.A00(contextA00, c37991kY, threadKey, threadCustomizationBIp, threadSummaryDataModelA002 != null ? threadSummaryDataModelA002.A00 : null, user, null, null, 2132029161, 2132029160));
                    bzuA05.A2R(migColorScheme);
                    c1gbA2N = bzuA05.A2N();
                } else {
                    FbUserSession fbUserSession3 = advancedCryptoSharedMediaTabContentImplementation.A03;
                    C41681s6 c41681s63 = advancedCryptoSharedMediaTabContentImplementation.A0A;
                    Context context = c41681s63.A0C;
                    String strA0t = C18N.A0t(context, 2132029158);
                    User user2 = advancedCryptoSharedMediaTabContentImplementation.A0L;
                    ThreadKey threadKey2 = advancedCryptoSharedMediaTabContentImplementation.A0D;
                    C27859DAp c27859DAp4 = advancedCryptoSharedMediaTabContentImplementation.A0C;
                    ThreadSummaryDataModel threadSummaryDataModelA003 = C27859DAp.A00(c27859DAp4);
                    ThreadCustomization threadCustomizationBIp2 = (threadSummaryDataModelA003 == null || (threadSummary2 = threadSummaryDataModelA003.A00) == null) ? null : threadSummary2.BIp();
                    C37991kY c37991kY2 = (C37991kY) C273418w.A0D(advancedCryptoSharedMediaTabContentImplementation.A06);
                    ThreadSummaryDataModel threadSummaryDataModelA004 = C27859DAp.A00(c27859DAp4);
                    String strA00 = AbstractC26512Cel.A00(context, c37991kY2, threadKey2, threadCustomizationBIp2, threadSummaryDataModelA004 != null ? threadSummaryDataModelA004.A00 : null, user2, null, null, 2132034624, 2132034623);
                    CharSequence charSequenceA0K2 = c41681s63.A0K(2132033080);
                    C27006CnI c27006CnI2 = advancedCryptoSharedMediaTabContentImplementation.A0K;
                    AbstractC22360AkL.A1N(fbUserSession3, c27006CnI2);
                    C109135Ai c109135Ai2 = new C109135Ai();
                    c109135Ai2.A00 = fbUserSession3;
                    c109135Ai2.A02 = migColorScheme;
                    c109135Ai2.A03 = charSequenceA0K2;
                    c109135Ai2.A01 = c27006CnI2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C24550Bhb c24550Bhb2 = new C24550Bhb();
                    c24550Bhb2.A00 = fbUserSession3;
                    c24550Bhb2.A04 = strA0t;
                    c24550Bhb2.A03 = strA00;
                    c24550Bhb2.A02 = migColorScheme;
                    c24550Bhb2.A01 = c109135Ai2;
                    c24550Bhb = c24550Bhb2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24550Bhb;
            }
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            FbUserSession fbUserSession4 = advancedCryptoSharedMediaTabContentImplementation.A03;
            C21n c21nA012 = ((C462121l) C272118f.A01(67915)).A01();
            if (c21nA012 != null && A04(c21nA012)) {
                C24750yX.A0G(fbUserSession4, 1);
                C109175Am c109175Am = new C109175Am();
                c109175Am.A01 = fbUserSession4;
                c109175Am.A00 = c21nA012;
                c109175Am.A02 = migColorScheme;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builderA0x.add((Object) c109175Am);
            }
            builderA0x.addAll(immutableListA01);
            C31881Euy c31881EuyA05 = C32014Exa.A05(advancedCryptoSharedMediaTabContentImplementation.A0A);
            c31881EuyA05.A2R(fbUserSession4);
            AbstractC22363AkO.A1N(c31881EuyA05, builderA0x.build());
            AbstractC22355AkG.A1H(c31881EuyA05, C29975E3q.A01(advancedCryptoSharedMediaTabContentImplementation, 6));
            c31881EuyA05.A01.A04 = advancedCryptoSharedMediaTabContentImplementation.A0B;
            c31881EuyA05.A0K();
            if (!C18P.A1Z(advancedCryptoSharedMediaTabContentImplementation.A0a)) {
                c31881EuyA05.A01.A02 = advancedCryptoSharedMediaTabContentImplementation.A02;
            }
            c1gbA2N = c31881EuyA05.A2N();
        }
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(LifecycleOwner lifecycleOwner, AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation) {
        boolean z;
        if (!C18P.A1Z(advancedCryptoSharedMediaTabContentImplementation.A0a)) {
            C27859DAp c27859DAp = advancedCryptoSharedMediaTabContentImplementation.A0C;
            DGL.A00(lifecycleOwner, c27859DAp.A08, C29975E3q.A01(advancedCryptoSharedMediaTabContentImplementation, 13), MinidumpReader.MODULE_FULL_SIZE);
            if (C18P.A1Z(advancedCryptoSharedMediaTabContentImplementation.A0V)) {
                z = advancedCryptoSharedMediaTabContentImplementation.A0i;
            }
            if (!c27859DAp.A0L) {
                if (z) {
                    c27859DAp.A0E(null, new C22395Akv(c27859DAp, 24));
                } else {
                    C27859DAp.A03(c27859DAp, -1L);
                }
            }
            c27859DAp.A0D(new C22430AlU(16, advancedCryptoSharedMediaTabContentImplementation, z));
            return;
        }
        C27859DAp c27859DAp2 = advancedCryptoSharedMediaTabContentImplementation.A0C;
        DGL.A00(lifecycleOwner, c27859DAp2.A08, C29975E3q.A01(advancedCryptoSharedMediaTabContentImplementation, 12), MinidumpReader.MODULE_FULL_SIZE);
        c27859DAp2.A0A(AbstractC93754aD.A09(advancedCryptoSharedMediaTabContentImplementation.A0P), C18P.A1Z(advancedCryptoSharedMediaTabContentImplementation.A0b));
        boolean zA1Z = C18P.A1Z(advancedCryptoSharedMediaTabContentImplementation.A0b);
        FbUserSession fbUserSession = advancedCryptoSharedMediaTabContentImplementation.A03;
        if (!zA1Z) {
            c27859DAp2.A0B(fbUserSession, C22605AoO.A01(advancedCryptoSharedMediaTabContentImplementation, 38));
            return;
        }
        C22605AoO c22605AoOA01 = C22605AoO.A01(advancedCryptoSharedMediaTabContentImplementation, 37);
        C24750yX.A0G(fbUserSession, 0);
        if (c27859DAp2.A0H == null || !AbstractC22361AkM.A1R()) {
            C28265DSl c28265DSl = new C28265DSl("TamClientAttachmentRangeGetRangeInfo", new C22475AmF(c22605AoOA01, 49));
            c27859DAp2.A0H = c28265DSl;
            C22388Ako.A05(AbstractC22359AkK.A0l(fbUserSession), c28265DSl, 61);
        }
    }

    public static final void A02(FbUserSession fbUserSession, AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation) {
        if (advancedCryptoSharedMediaTabContentImplementation.A0e || !C18N.A1X(C1CO.A08(), 36320747421319959L)) {
            A03(advancedCryptoSharedMediaTabContentImplementation);
            return;
        }
        advancedCryptoSharedMediaTabContentImplementation.A0I.A0A(A0l, C0RG.A0C);
        C27859DAp c27859DAp = advancedCryptoSharedMediaTabContentImplementation.A0C;
        ECS ecs = (ECS) c27859DAp.A08.getValue();
        int iA04 = ecs != null ? C18N.A04(ecs) : 0;
        int iA0A = C18P.A0A(advancedCryptoSharedMediaTabContentImplementation.A0X);
        int iA0A2 = C18P.A0A(advancedCryptoSharedMediaTabContentImplementation.A0W);
        int iA0A3 = C18P.A0A(advancedCryptoSharedMediaTabContentImplementation.A0Y) - iA04;
        if (iA0A3 > 0) {
            iA0A = Math.min(iA0A3, C18P.A0A(advancedCryptoSharedMediaTabContentImplementation.A0U));
            iA0A2 = C18P.A0A(advancedCryptoSharedMediaTabContentImplementation.A0T);
        }
        c27859DAp.A0C(advancedCryptoSharedMediaTabContentImplementation.A0N, advancedCryptoSharedMediaTabContentImplementation.A0O, new C22371AkX(8, fbUserSession, advancedCryptoSharedMediaTabContentImplementation), C29975E3q.A01(advancedCryptoSharedMediaTabContentImplementation, 9), iA0A, iA0A2, 0);
    }

    public static final void A03(AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation) {
        if (!advancedCryptoSharedMediaTabContentImplementation.A0i || !C18P.A1Z(advancedCryptoSharedMediaTabContentImplementation.A0V) || advancedCryptoSharedMediaTabContentImplementation.A0g) {
            CZT czt = advancedCryptoSharedMediaTabContentImplementation.A0I;
            EnumC25958CLe enumC25958CLe = A0l;
            czt.A08(enumC25958CLe);
            advancedCryptoSharedMediaTabContentImplementation.A0j = false;
            advancedCryptoSharedMediaTabContentImplementation.A0G.A00(enumC25958CLe);
            return;
        }
        advancedCryptoSharedMediaTabContentImplementation.A0I.A0A(A0l, C0RG.A00);
        C27859DAp c27859DAp = advancedCryptoSharedMediaTabContentImplementation.A0C;
        C22388Ako c22388AkoA00 = C22388Ako.A00(advancedCryptoSharedMediaTabContentImplementation, 130);
        c27859DAp.A0E(new C22475AmF(c22388AkoA00, 47), new C22732Aqe(42, C29975E3q.A01(advancedCryptoSharedMediaTabContentImplementation, 11), c27859DAp, c22388AkoA00));
    }

    public static final boolean A04(C21n c21n) {
        C21n c21n2 = C21n.A06;
        if (c21n != c21n2 && c21n != C21n.A03) {
            return false;
        }
        if (c21n == c21n2 && C18N.A1X(C1CO.A03(), 72342998909920663L)) {
            return true;
        }
        if (c21n == C21n.A03 && C18N.A1X(C1CO.A03(), 72342998909855126L)) {
            return true;
        }
        return C18N.A1X(C1CO.A03(), 72342998909789589L);
    }

    public final void A05() {
        CZT czt = this.A0I;
        FbUserSession fbUserSession = this.A03;
        czt.A06(fbUserSession, EnumC25958CLe.A04);
        if (C18P.A1Z(this.A0a)) {
            boolean zA1Z = C18P.A1Z(this.A0b);
            C27859DAp c27859DAp = this.A0C;
            if (!zA1Z) {
                c27859DAp.A07().A02(c27859DAp.A0G.A01);
                return;
            }
            C1738789y c1738789yA07 = c27859DAp.A07();
            C5Q4.A01((C5Q4) C273418w.A0D(c1738789yA07.A01)).A01(0, c27859DAp.A0G.A01);
            return;
        }
        if (!this.A0f) {
            if (!C18O.A1Y(this.A0M, true)) {
                if (this.A0M == null) {
                    C27991DHn.A00(((C22A) AbstractC29061Hl.A06(AbstractC165627oS.A0L().A02(), 66213)).A0G("armadillo_thread_gallery", false, true, false), this, 28);
                    return;
                }
                return;
            }
            fbUserSession = this.A03;
        }
        A02(fbUserSession, this);
    }
}
