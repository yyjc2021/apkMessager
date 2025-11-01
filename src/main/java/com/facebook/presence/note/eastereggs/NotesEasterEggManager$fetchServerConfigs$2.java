package com.facebook.presence.note.eastereggs;

import android.content.Context;
import android.graphics.Color;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC1519679d;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C122745qB;
import p000X.C122845qO;
import p000X.C18N;
import p000X.C18O;
import p000X.C1O9;
import p000X.C24750yX;
import p000X.C35791gc;
import p000X.C4GG;
import p000X.C4Pv;
import p000X.C5L7;
import p000X.C5qN;
import p000X.C81343q8;
import p000X.C81653qe;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC93654a1;
import p000X.P1N;

@DebugMetadata(m488c = "com.facebook.presence.note.eastereggs.NotesEasterEggManager$fetchServerConfigs$2", m489f = "NotesEasterEggManager.kt", i = {}, m490l = {192}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class NotesEasterEggManager$fetchServerConfigs$2 extends C0NU implements Function2 {
    public final /* synthetic */ Context $context;
    public int label;
    public final /* synthetic */ C81343q8 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotesEasterEggManager$fetchServerConfigs$2(Context context, C81343q8 c81343q8, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.this$0 = c81343q8;
        this.$context = context;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new NotesEasterEggManager$fetchServerConfigs$2(this.$context, this.this$0, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((NotesEasterEggManager$fetchServerConfigs$2) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:22|(2:24|(2:79|78)(1:76))(1:75)|27|70|28|77|(1:30)(1:42)|31|(1:33)(1:41)|34|(1:36)(1:40)|37|(1:39)(1:43)|(2:45|47)(1:46)|48|49|(2:52|50)|82|53|(2:56|54)|80|78|20) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0175, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0176, code lost:
    
        p000X.C18960nH.A0H("NotesEasterEggManager", "Failed to parse color", r2);
     */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List listA0t;
        C81653qe c81653qeAso;
        HT4 ht4A0J;
        Object objA00 = obj;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(objA00);
            AbstractC272018e.A05(68418);
            if (!C35791gc.A01(this.this$0.A00)) {
                this.this$0.A06.clear();
                this.this$0.A02.clear();
                return C0Es.A00;
            }
            C84793wt c84793wtA0F = C18O.A0F(new GraphQlQueryParamSet(), new C84783ws(C122745qB.class, null, "MessengerNotesEasterEggQuery", null, "fbandroid", null, 14455326, 0, 2529806684L, 2529806684L, false, true));
            c84793wtA0F.A0C(86400L);
            c84793wtA0F.A0B(86400L);
            SettableFuture settableFutureA06 = C1O9.A02(this.this$0.A00).A06(c84793wtA0F);
            this.label = 1;
            objA00 = C5L7.A00(settableFutureA06, this);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        this.this$0.A01.clear();
        HT4 ht4 = (HT4) ((AbstractC1519679d) objA00).A03;
        if (ht4 == null || (ht4A0J = C18N.A0J(ht4, C5qN.class, -189411954, 1116507859)) == null) {
            listA0t = AnonymousClass001.A0t();
        } else {
            listA0t = ht4A0J.A0c(-1583571261, C122845qO.class, -117536405);
            C24750yX.A0C(listA0t);
        }
        List list = listA0t;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((HT4) it.next()).A0M(2026375485, C4Pv.class, 1052937933));
        }
        Iterator it2 = arrayListA1R.iterator();
        while (it2.hasNext()) {
            HT4 ht42 = (HT4) it2.next();
            List list2 = this.this$0.A01;
            ImmutableList immutableListA0Z = ht42.A0Z(144957355);
            C24750yX.A0C(immutableListA0Z);
            list2.addAll(immutableListA0Z);
        }
        this.this$0.A06.clear();
        this.this$0.A02.clear();
        C81343q8 c81343q8 = this.this$0;
        ConcurrentHashMap concurrentHashMap = c81343q8.A05;
        concurrentHashMap.clear();
        ConcurrentHashMap concurrentHashMap2 = c81343q8.A04;
        concurrentHashMap2.clear();
        Iterator it3 = arrayListA1R.iterator();
        while (it3.hasNext()) {
            HT4 ht43 = (HT4) it3.next();
            ImmutableList immutableListA0Z2 = ht43.A0Z(523149226);
            C24750yX.A0C(immutableListA0Z2);
            if (immutableListA0Z2.isEmpty()) {
                ImmutableList immutableListA0Z3 = ht43.A0Z(1352474772);
                C24750yX.A0C(immutableListA0Z3);
                if (immutableListA0Z3.isEmpty()) {
                }
            }
            InterfaceC93654a1 interfaceC93654a1 = (InterfaceC93654a1) c81343q8.A03.get(ht43.A0t(804465082));
            String strA0t = ht43.A0t(-2115337775);
            C81653qe c81653qeAg8 = null;
            Integer numValueOf = strA0t != null ? Integer.valueOf(Color.parseColor(strA0t)) : null;
            String strA0t2 = ht43.A0t(-1636913680);
            Integer numValueOf2 = strA0t2 != null ? Integer.valueOf(Color.parseColor(strA0t2)) : null;
            String strA0t3 = ht43.A0t(-2023374208);
            Integer numValueOf3 = strA0t3 != null ? Integer.valueOf(Color.parseColor(strA0t3)) : null;
            String strA0t4 = ht43.A0t(-818094361);
            Integer numValueOf4 = strA0t4 != null ? Integer.valueOf(Color.parseColor(strA0t4)) : null;
            if (interfaceC93654a1 != null) {
                c81653qeAso = interfaceC93654a1.Aso();
                c81653qeAg8 = interfaceC93654a1.Ag8();
            } else {
                c81653qeAso = null;
            }
            P1N p1n = new P1N(c81653qeAso, c81653qeAg8, numValueOf, numValueOf2, numValueOf3, numValueOf4);
            ImmutableList immutableListA0Z4 = ht43.A0Z(523149226);
            C24750yX.A0C(immutableListA0Z4);
            C4GG c4ggA0e = C18N.A0e(immutableListA0Z4);
            while (c4ggA0e.hasNext()) {
                concurrentHashMap.put(c4ggA0e.next(), p1n);
            }
            ImmutableList immutableListA0Z5 = ht43.A0Z(1352474772);
            C24750yX.A0C(immutableListA0Z5);
            C4GG c4ggA0e2 = C18N.A0e(immutableListA0Z5);
            while (c4ggA0e2.hasNext()) {
                concurrentHashMap2.put(c4ggA0e2.next(), p1n);
            }
        }
        return C0Es.A00;
    }
}
