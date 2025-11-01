package com.facebook.messaging.sharedcontent.plugins.media.tabcontent;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.sharedmedia.SharedMediaDataModel;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharedalbum.viewstate.SharedAlbumsViewState;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p000X.AbstractC16250gj;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22363AkO;
import p000X.AbstractC26512Cel;
import p000X.AbstractC272018e;
import p000X.AbstractC89334Eq;
import p000X.AnonymousClass001;
import p000X.BZU;
import p000X.C0X0;
import p000X.C109195Ao;
import p000X.C17700kr;
import p000X.C183858kx;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C4;
import p000X.C1CO;
import p000X.C1GB;
import p000X.C24135Bau;
import p000X.C24750yX;
import p000X.C25388Bvo;
import p000X.C26196CYc;
import p000X.C26513Cem;
import p000X.C27008CnK;
import p000X.C27011CnN;
import p000X.C273418w;
import p000X.C27465CvZ;
import p000X.C29975E3q;
import p000X.C2MT;
import p000X.C31881Euy;
import p000X.C32014Exa;
import p000X.C37991kY;
import p000X.C41681s6;
import p000X.C52082Sn;
import p000X.C59Q;
import p000X.C5AY;
import p000X.CJ6;
import p000X.CKB;
import p000X.CZT;
import p000X.Cy5;
import p000X.EnumC25958CLe;
import p000X.InterfaceC30150EAk;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class SharedMediaTabContentImplementation {
    public static final EnumC25958CLe A0T = EnumC25958CLe.A07;
    public View A00;
    public C0X0 A01;
    public AbstractC89334Eq A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C41681s6 A09;
    public C52082Sn A0A;
    public C26196CYc A0B;
    public ThreadKey A0C;
    public ThreadSummary A0D;
    public InterfaceC30150EAk A0E;
    public Cy5 A0F;
    public SharedAlbumsViewState A0G;
    public C27465CvZ A0H;
    public CKB A0I;
    public C26513Cem A0J;
    public CZT A0K;
    public C27008CnK A0L;
    public User A0M;
    public Set A0N;
    public Set A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:188:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x005d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0032 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v3, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.google.common.collect.ImmutableList$Builder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C1GB A00(SharedMediaTabContentImplementation sharedMediaTabContentImplementation, MigColorScheme migColorScheme) {
        C1GB c1gbA2N;
        ThreadSummary threadSummary;
        List list;
        ?? A0u;
        Iterable iterableA1F;
        ImmutableList immutableListA02;
        SharedMediaDataModel sharedMediaDataModel;
        C5AY c5ay;
        ThreadSummary threadSummary2;
        List list2;
        Set set;
        CJ6 cj6;
        SharedMediaDataModel sharedMediaDataModel2;
        MediatorLiveData mediatorLiveData = sharedMediaTabContentImplementation.A0B.A03;
        if (mediatorLiveData.mObservers.A00 <= 0) {
            Set set2 = sharedMediaTabContentImplementation.A0N;
            if (!set2.isEmpty() && sharedMediaTabContentImplementation.A0S && sharedMediaTabContentImplementation.A0P) {
                C24135Bau c24135Bau = new C24135Bau();
                c24135Bau.A00 = migColorScheme;
                c24135Bau.A01 = set2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24135Bau;
            }
            C41681s6 c41681s6 = sharedMediaTabContentImplementation.A09;
            BZU bzuA05 = C25388Bvo.A05(c41681s6);
            bzuA05.A2Q(sharedMediaTabContentImplementation.A03);
            bzuA05.A2P(2132029158);
            Context contextA00 = C41681s6.A00(c41681s6);
            User user = sharedMediaTabContentImplementation.A0M;
            ThreadKey threadKey = sharedMediaTabContentImplementation.A0C;
            LiveData liveData = sharedMediaTabContentImplementation.A0B.A02;
            ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) liveData.getValue();
            ThreadCustomization threadCustomizationBIp = (threadSummaryDataModel == null || (threadSummary = threadSummaryDataModel.A00) == null) ? null : threadSummary.BIp();
            C37991kY c37991kY = (C37991kY) C273418w.A0D(sharedMediaTabContentImplementation.A04);
            ThreadSummaryDataModel threadSummaryDataModel2 = (ThreadSummaryDataModel) liveData.getValue();
            bzuA05.A2S(AbstractC26512Cel.A00(contextA00, c37991kY, threadKey, threadCustomizationBIp, threadSummaryDataModel2 != null ? threadSummaryDataModel2.A00 : null, user, 2132029159, 2132029162, 2132029161, 2132029160));
            bzuA05.A2R(migColorScheme);
            c1gbA2N = bzuA05.A2N();
        } else {
            ImmutableMap immutableMap = (ImmutableMap) mediatorLiveData.getValue();
            if (immutableMap == null || (sharedMediaDataModel2 = (SharedMediaDataModel) immutableMap.get("PHOTO_AND_VIDEO")) == null || (list = sharedMediaDataModel2.A00) == null) {
                list = C17700kr.A00;
            }
            if (sharedMediaTabContentImplementation.A0S) {
                if (sharedMediaTabContentImplementation.A0P) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj : list) {
                        int iOrdinal = ((SharedMedia) obj).A03.A0R.ordinal();
                        if (iOrdinal == 0) {
                            set = sharedMediaTabContentImplementation.A0N;
                            if (set.isEmpty()) {
                                arrayListA0t.add(obj);
                            } else {
                                cj6 = CJ6.A02;
                                if (!set.contains(cj6)) {
                                }
                            }
                        } else if (iOrdinal == 1) {
                            set = sharedMediaTabContentImplementation.A0N;
                            if (set.isEmpty()) {
                                arrayListA0t.add(obj);
                            } else {
                                cj6 = CJ6.A03;
                                if (!set.contains(cj6)) {
                                    arrayListA0t.add(obj);
                                }
                            }
                        }
                    }
                    list = arrayListA0t;
                }
                if (sharedMediaTabContentImplementation.A0Q) {
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    for (Object obj2 : list) {
                        SharedMedia sharedMedia = (SharedMedia) obj2;
                        if (sharedMediaTabContentImplementation.A0O.isEmpty() || sharedMediaTabContentImplementation.A0O.contains(sharedMedia.A04)) {
                            arrayListA0t2.add(obj2);
                        }
                    }
                    list = arrayListA0t2;
                }
            }
            C273418w.A0G(sharedMediaTabContentImplementation.A08);
            AbstractC165607oQ.A1O(sharedMediaTabContentImplementation.A09);
            ThreadSummaryDataModel threadSummaryDataModel3 = (ThreadSummaryDataModel) sharedMediaTabContentImplementation.A0B.A02.getValue();
            ThreadSummary threadSummary3 = threadSummaryDataModel3 != null ? threadSummaryDataModel3.A00 : null;
            C27008CnK c27008CnK = sharedMediaTabContentImplementation.A0L;
            C18O.A1M(list, 2, c27008CnK);
            if (list.isEmpty()) {
                A0u = C17700kr.A00;
            } else {
                int size = ((list.size() + 3) - 1) / 3;
                A0u = AnonymousClass001.A0u(size);
                for (int i = 0; i < size; i++) {
                    C27011CnN c27011CnN = new C27011CnN(c27008CnK);
                    C59Q c59q = new C59Q();
                    c59q.A02 = 688324599 + i;
                    c59q.A05 = list;
                    c59q.A03 = threadSummary3;
                    c59q.A04 = c27011CnN;
                    c59q.A00 = i * 3;
                    c59q.A01 = 3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A0u.add(c59q);
                }
            }
            if (!A0u.isEmpty() || sharedMediaTabContentImplementation.A0O.isEmpty()) {
                ?? Builder = ImmutableList.builder();
                boolean zA1b = AbstractC165607oQ.A1b(list);
                AbstractC272018e.A05(147485);
                FbUserSession fbUserSession = sharedMediaTabContentImplementation.A03;
                if (C18N.A1X(C1CO.A0A(fbUserSession), 36320811845632871L)) {
                    SharedAlbumsViewState sharedAlbumsViewState = sharedMediaTabContentImplementation.A0G;
                    int size2 = (sharedAlbumsViewState == null || (list2 = sharedAlbumsViewState.A01) == null) ? 0 : list2.size();
                    SharedAlbumsViewState sharedAlbumsViewState2 = sharedMediaTabContentImplementation.A0G;
                    if (sharedAlbumsViewState2 != null) {
                        List list3 = sharedAlbumsViewState2.A01;
                        InterfaceC30150EAk interfaceC30150EAk = sharedMediaTabContentImplementation.A0E;
                        ThreadKey threadKey2 = sharedMediaTabContentImplementation.A0C;
                        C18P.A1J(list3, interfaceC30150EAk);
                        C24750yX.A0G(threadKey2, 6);
                        c5ay = new C5AY();
                        c5ay.A04 = list3;
                        c5ay.A03 = migColorScheme;
                        c5ay.A02 = interfaceC30150EAk;
                        c5ay.A05 = zA1b;
                        c5ay.A00 = size2;
                        c5ay.A01 = threadKey2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        c5ay = null;
                    }
                    LiveData liveData2 = sharedMediaTabContentImplementation.A0B.A02;
                    ThreadSummaryDataModel threadSummaryDataModel4 = (ThreadSummaryDataModel) liveData2.getValue();
                    boolean z = ((threadSummaryDataModel4 == null || (threadSummary2 = threadSummaryDataModel4.A00) == null) ? null : threadSummary2.BJ7()) == C2MT.A05;
                    if (size2 == 0) {
                        C183858kx c183858kx = (C183858kx) C273418w.A0D(sharedMediaTabContentImplementation.A05);
                        ThreadKey threadKey3 = sharedMediaTabContentImplementation.A0C;
                        ThreadSummaryDataModel threadSummaryDataModel5 = (ThreadSummaryDataModel) liveData2.getValue();
                        if (!c183858kx.A00(fbUserSession, threadKey3, threadSummaryDataModel5 != null ? threadSummaryDataModel5.A00 : null) || z) {
                            iterableA1F = C17700kr.A00;
                        }
                        Builder.addAll(iterableA1F);
                        Builder.addAll(A0u);
                        ImmutableMap immutableMap2 = (ImmutableMap) mediatorLiveData.getValue();
                        immutableListA02 = C1C4.A02(Builder, !"LOADING".equals((immutableMap2 != null || (sharedMediaDataModel = (SharedMediaDataModel) immutableMap2.get("PHOTO_AND_VIDEO")) == null) ? null : sharedMediaDataModel.A03) ? C24750yX.A07(new C109195Ao(migColorScheme)) : C17700kr.A00);
                        if (immutableListA02.isEmpty()) {
                            C31881Euy c31881EuyA05 = C32014Exa.A05(sharedMediaTabContentImplementation.A09);
                            c31881EuyA05.A2R(sharedMediaTabContentImplementation.A03);
                            AbstractC22363AkO.A1N(c31881EuyA05, immutableListA02);
                            AbstractC22355AkG.A1H(c31881EuyA05, C29975E3q.A01(sharedMediaTabContentImplementation, 21));
                            AbstractC89334Eq abstractC89334Eq = sharedMediaTabContentImplementation.A02;
                            C32014Exa c32014Exa = c31881EuyA05.A01;
                            c32014Exa.A02 = abstractC89334Eq;
                            c32014Exa.A04 = sharedMediaTabContentImplementation.A0A;
                            c31881EuyA05.A0K();
                            c1gbA2N = c31881EuyA05.A2N();
                        }
                    }
                    iterableA1F = AbstractC16250gj.A1F(c5ay);
                    Builder.addAll(iterableA1F);
                    Builder.addAll(A0u);
                    ImmutableMap immutableMap22 = (ImmutableMap) mediatorLiveData.getValue();
                    if (immutableMap22 != null) {
                        immutableListA02 = C1C4.A02(Builder, !"LOADING".equals((immutableMap22 != null || (sharedMediaDataModel = (SharedMediaDataModel) immutableMap22.get("PHOTO_AND_VIDEO")) == null) ? null : sharedMediaDataModel.A03) ? C24750yX.A07(new C109195Ao(migColorScheme)) : C17700kr.A00);
                        if (immutableListA02.isEmpty()) {
                        }
                    }
                }
            }
        }
        C24750yX.A0C(c1gbA2N);
        return c1gbA2N;
    }
}
