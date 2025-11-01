package p000X;

import android.content.Context;
import android.content.Intent;
import androidx.room.MultiInstanceInvalidationClient$invalidationCallback$1;
import androidx.room.TriggerBasedInvalidationTracker;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.4qE */
/* loaded from: classes4.dex */
public final class C102364qE {
    public Intent A00;
    public CXd A01;
    public final C79B A02;
    public final TriggerBasedInvalidationTracker A03;
    public final Object A04;
    public final Map A05;
    public final ReentrantLock A06;
    public final Function0 A07;
    public final Function0 A08;
    public final String[] A09;
    public final C102384qI A0A;
    public final Map A0B;
    public final Map A0C;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.4qI] */
    public C102364qE(final C79B c79b, Map map, Map map2, String... strArr) {
        this.A02 = c79b;
        this.A0B = map;
        this.A0C = map2;
        this.A09 = strArr;
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = new TriggerBasedInvalidationTracker(c79b, map, map2, new C22437Alb(this, 0), strArr, c79b.A06);
        this.A03 = triggerBasedInvalidationTracker;
        this.A05 = new LinkedHashMap();
        this.A06 = new ReentrantLock();
        this.A08 = new C63842us(this, 0);
        this.A07 = new C63842us(this, 1);
        this.A0A = new Object(c79b) { // from class: X.4qI
            public final C79B A00;
            public final Set A01;

            {
                this.A00 = c79b;
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
                C24750yX.A0C(setNewSetFromMap);
                this.A01 = setNewSetFromMap;
            }
        };
        this.A04 = new Object();
        triggerBasedInvalidationTracker.A00 = new C63842us(this, 2);
    }

    @NeverInline
    public final Object A00(InterfaceC09350Kg interfaceC09350Kg) {
        Object objA05;
        C79B c79b = this.A02;
        return ((!c79b.A0F() || c79b.A0G()) && (objA05 = this.A03.A05(interfaceC09350Kg)) == C0AY.A02) ? objA05 : C0Es.A00;
    }

    public final void A01(Context context, Intent intent, String str) {
        this.A00 = intent;
        CXd cXd = new CXd();
        cXd.A07 = str;
        cXd.A05 = this;
        cXd.A01 = context.getApplicationContext();
        C4D0 c4d0 = this.A02.A05;
        if (c4d0 == null) {
            C24750yX.A0O("coroutineScope");
            throw C0RU.createAndThrow();
        }
        cXd.A09 = c4d0;
        cXd.A08 = new AtomicBoolean(true);
        cXd.A0A = C0Am.A00(C0RG.A00, 0, 0);
        cXd.A06 = new C27085Coc(cXd, this.A09);
        cXd.A03 = new MultiInstanceInvalidationClient$invalidationCallback$1(cXd);
        cXd.A02 = new ServiceConnectionC1927597d(cXd, 0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = cXd;
    }
}
