package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model.ThirdPartyAppsSettingsRepository;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.GiC */
/* loaded from: classes7.dex */
public final class C34959GiC implements E7B {
    public final /* synthetic */ C30607EVz A00;
    public final /* synthetic */ ImmutableList A01;
    public final /* synthetic */ boolean A02;

    public C34959GiC(C30607EVz c30607EVz, ImmutableList immutableList, boolean z) {
        this.A00 = c30607EVz;
        this.A01 = immutableList;
        this.A02 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0454  */
    @Override // p000X.E7B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC874845h ALj(C44101wk c44101wk) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Boolean bool;
        Boolean bool2;
        Context context = c44101wk.A0C;
        C51S c51s = (C51S) C28231Dh.A01(context, 65901);
        C272118f.A01(66034);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ImmutableList immutableList = this.A01;
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            C4GG it2 = ((C31751Eru) it.next()).A01.iterator();
            while (it2.hasNext()) {
                hashSetA0x.add(((FSz) it2.next()).A00);
            }
        }
        Iterator it3 = hashSetA0x.iterator();
        while (it3.hasNext()) {
            C31768EsK c31768EsK = (C31768EsK) it3.next();
            C30607EVz c30607EVz = this.A00;
            NavigationTrigger navigationTrigger = C30607EVz.A1A;
            ECF.A0d(c30607EVz.A0t).A01(c31768EsK, "render started");
        }
        C30607EVz c30607EVz2 = this.A00;
        if (C30607EVz.A0Q(c30607EVz2) && C18N.A1X(C1CO.A05(c30607EVz2.A07), 72340211478893047L)) {
            AbstractC30195ECn.A00().A01(context, C2ON.A0m, c30607EVz2.A07);
        }
        C4GG it4 = immutableList.iterator();
        while (it4.hasNext() && !((C31751Eru) it4.next()).A02) {
        }
        C4IH c4ih = (C4IH) C272118f.A01(67605);
        Integer num = c30607EVz2.A0U;
        Integer num2 = C0RG.A00;
        if (num == num2 && c30607EVz2.A0S.isEmpty() && AbstractC29281Ij.A0A(c30607EVz2.A0V) && !c4ih.A03(C0RG.A0C)) {
            z = true;
            if (((GJT) c30607EVz2.A0q.get()).A01(c30607EVz2.A07)) {
            }
        } else {
            z = false;
        }
        C32124EzO c32124EzO = new C32124EzO();
        c32124EzO.A00 = c30607EVz2.A07;
        c32124EzO.A0I = immutableList;
        c32124EzO.A0R = this.A02;
        c32124EzO.A0S = !AbstractC29281Ij.A09(c30607EVz2.A0V);
        c32124EzO.A0Q = ((C126125wc) c30607EVz2.A0y.get()).A00.A0T();
        c32124EzO.A0T = c30607EVz2.A0c;
        c32124EzO.A0O = C18O.A1T(c30607EVz2.A01);
        c32124EzO.A0P = c30607EVz2.A03 > 0;
        C41321rL c41321rL = c30607EVz2.A18;
        c32124EzO.A0Y = c41321rL.A0H(c30607EVz2.A07);
        c32124EzO.A0f = z;
        c32124EzO.A0D = Gv5.A03(this, 68);
        c32124EzO.A08 = Gv5.A03(this, 71);
        C22937Au9 c22937Au9 = (C22937Au9) C272118f.A01(82551);
        C41121qz c41121qz = (C41121qz) C272118f.A01(83029);
        if (c30607EVz2.A0U == num2 && c30607EVz2.A0S.isEmpty() && AbstractC29281Ij.A0A(c30607EVz2.A0V)) {
            FbUserSession fbUserSession = c30607EVz2.A07;
            C24750yX.A0G(fbUserSession, 0);
            if (((C34331dm) C273418w.A0D(c22937Au9.A00)).A03(fbUserSession, 66) && C18N.A1X(C22937Au9.A01(c22937Au9), 36320283565047975L) && c41121qz.A00() && (!C18N.A1X(C22937Au9.A01(c22937Au9), 36323118242942856L) || C18N.A1X(C22937Au9.A01(c22937Au9), 36323118243532689L))) {
                if (z) {
                    G8O g8o = (G8O) c30607EVz2.A0w.get();
                    FbUserSession fbUserSession2 = c30607EVz2.A07;
                    M4OmnipickerParam m4OmnipickerParamA01 = C30607EVz.A01(c30607EVz2);
                    if (!g8o.A00(context, fbUserSession2, m4OmnipickerParamA01.A01, m4OmnipickerParamA01, m4OmnipickerParamA01.A0F)) {
                    }
                }
                z2 = true;
            }
        } else {
            z2 = false;
        }
        c32124EzO.A0Z = z2;
        c32124EzO.A06 = Gv5.A03(this, 72);
        C53222Yx c53222Yx = (C53222Yx) C272118f.A01(68618);
        if (c30607EVz2.A0U == num2 && c30607EVz2.A0S.isEmpty() && AbstractC29281Ij.A0A(c30607EVz2.A0V) && (C18N.A1X(C53222Yx.A00(c53222Yx), 36318990780152603L) || (C18N.A1X(C53222Yx.A00(c53222Yx), 36318990782380843L) && ((GJT) c30607EVz2.A0q.get()).A01(c30607EVz2.A07)))) {
            z3 = true;
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(((C118315hS) C272118f.A01(68126)).A00), "messenger_discoverable_broadcast_chats_client_events");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A0I("action_name");
                C62112rg.A07(c62112rgA0A, TraceFieldType.AdhocEventName, 4);
                c62112rgA0A.A5q(CO7.A0G, "surface_name");
                c62112rgA0A.A0I("parent_surface_name");
                C62112rg.A07(c62112rgA0A, "source_name", 16);
                c62112rgA0A.Beo();
            }
            C51b c51b = C51b.A04;
            ImmutableList immutableListM410of = ImmutableList.m410of();
            C24750yX.A0G(immutableListM410of, 11);
            C30244EEs c30244EEs = new C30244EEs(null, null, null, c51b, null, null, null, immutableListM410of, null, null, null, "", null, null, null, null, null, null, 2, 2, -1, 0, false, false, false, true);
            C2BJ c2bj = c30607EVz2.A0G;
            if (c2bj.A07) {
                C2BJ.A00(c2bj).A02(AbstractC93734aB.A0y(c30244EEs), null);
            }
        } else {
            z3 = false;
        }
        c32124EzO.A0c = z3;
        c32124EzO.A0B = Gv5.A03(this, 73);
        c32124EzO.A0W = C30607EVz.A0Q(c30607EVz2);
        if (C30607EVz.A0P(c30607EVz2)) {
            C272118f.A01(67919);
            z4 = C18N.A1X(C1CO.A0A(c30607EVz2.A07), 36323766783005295L);
        }
        c32124EzO.A0X = z4;
        c32124EzO.A0d = (C18N.A1X(C41321rL.A01(c41321rL), 36321421731776094L) && (bool2 = (Boolean) ((ThirdPartyAppsSettingsRepository) c30607EVz2.A0D.get()).A00.getValue()) != null && bool2.booleanValue()) ? C30607EVz.A0P(c30607EVz2) : false;
        c32124EzO.A0E = Gv5.A03(this, 74);
        c32124EzO.A0e = (C18N.A1X(C41321rL.A01(c41321rL), 36321421731907168L) && (bool = (Boolean) ((ThirdPartyAppsSettingsRepository) c30607EVz2.A0D.get()).A00.getValue()) != null && bool.booleanValue()) ? C30607EVz.A0P(c30607EVz2) : false;
        c32124EzO.A0F = Gv5.A03(this, 75);
        c32124EzO.A05 = Gv5.A03(this, 76);
        c32124EzO.A07 = Gv5.A03(this, 77);
        c32124EzO.A0C = Gv5.A03(this, 78);
        if (C30607EVz.A0P(c30607EVz2)) {
            AbstractC272018e.A05(68418);
            FbUserSession fbUserSession3 = c30607EVz2.A07;
            Preconditions.checkNotNull(fbUserSession3);
            z5 = C18N.A1X(C1CO.A05(fbUserSession3), 72340576554980897L);
        }
        c32124EzO.A0a = z5;
        if (C30607EVz.A0P(c30607EVz2)) {
            C36251hR c36251hR = (C36251hR) C272118f.A01(98436);
            Preconditions.checkNotNull(c30607EVz2.A07);
            if (C18N.A1X(c36251hR.A00, 36322959329218092L)) {
                AbstractC272018e.A05(68418);
                FbUserSession fbUserSession4 = c30607EVz2.A07;
                Preconditions.checkNotNull(fbUserSession4);
                z6 = C18N.A1X(C1CO.A05(fbUserSession4), 72340576557209141L);
            }
        }
        c32124EzO.A0b = z6;
        c32124EzO.A09 = Gv5.A03(this, 69);
        c32124EzO.A0A = Gv5.A03(this, 70);
        c32124EzO.A0V = c30607EVz2.A0O.A09(c30607EVz2.A0S);
        c32124EzO.A0U = c30607EVz2.A0O.A08(c30607EVz2.A0S);
        c32124EzO.A0N = c30607EVz2.A0S.size() >= C5QC.A00() - 1;
        c32124EzO.A0H = new EEX(this, 15);
        c32124EzO.A03 = new C35248Goh(c51s, this);
        c32124EzO.A04 = new C35420Grk(this, 3);
        c32124EzO.A01 = c30607EVz2.A0G;
        c32124EzO.A0M = c30607EVz2.A0X;
        c32124EzO.A0L = String.valueOf(c30607EVz2.A0S.hashCode());
        c32124EzO.A02 = c30607EVz2.A0M.A01();
        c32124EzO.A0J = c30607EVz2.A0S;
        c32124EzO.A0G = (MigColorScheme) AbstractC272018e.A07(c30607EVz2.A04, 66203);
        c32124EzO.A0K = c30607EVz2.A0V;
        Iterator it5 = hashSetA0x.iterator();
        while (it5.hasNext()) {
            ECF.A0d(c30607EVz2.A0t).A01((C31768EsK) it5.next(), "render ended");
        }
        return c32124EzO;
    }
}
