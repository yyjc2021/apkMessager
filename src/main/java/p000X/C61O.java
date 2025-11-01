package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.61O, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C61O extends C7M2 {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C61Q A03;
    public final C61R A04;
    public final C61P A05;
    public final Map A06;
    public final C0K4 A07;
    public final C77713jH A08;

    public C61O(C61P c61p) {
        C24750yX.A0G(c61p, 1);
        this.A05 = c61p;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A02 = C273318u.A01(contextA00, 65552);
        this.A01 = C273318u.A00(115488);
        this.A08 = (C77713jH) C272118f.A01(32774);
        this.A00 = C273518x.A00(131160);
        Map mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        C24750yX.A0C(mapSynchronizedMap);
        this.A06 = mapSynchronizedMap;
        this.A03 = new C61Q(this);
        this.A04 = new C61R(this);
        this.A07 = AnonymousClass016.A01(new C186528qB(this, 3));
    }

    @NeverInline
    public static final void A00(C61O c61o) {
        ImmutableList immutableListReverse = AbstractC07670Bu.A00(c61o.A06.values()).reverse();
        C24750yX.A0C(immutableListReverse);
        c61o.A09(immutableListReverse);
    }

    @Override // p000X.InterfaceC163107ju
    public void CrH(int i) {
        if (i == 2) {
            A00(this);
        }
    }
}
