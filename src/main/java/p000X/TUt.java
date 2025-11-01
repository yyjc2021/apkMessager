package p000X;

import androidx.compose.runtime.snapshots.Snapshot;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public abstract class TUt {
    public static final S5M A00(Function1 function1, Function1 function12) {
        S5M s5m;
        S5M s5mA0L;
        Snapshot snapshotA00 = TWG.A00();
        if (!(snapshotA00 instanceof S5M) || (s5m = (S5M) snapshotA00) == null || (s5mA0L = s5m.A0L(function1, function12)) == null) {
            throw AnonymousClass001.A0P("Cannot create a mutable snapshot of an read-only snapshot");
        }
        return s5mA0L;
    }

    public static final C58633Ta6 A01(Function2 function2) {
        TWG.A0A(TWG.A09);
        synchronized (TWG.A08) {
            TWG.A02 = AbstractC12100Xa.A0f(function2, TWG.A02);
        }
        return new U7Z() { // from class: X.Ta6
            public /* synthetic */ C58633Ta6() {
            }

            @Override // p000X.U7Z
            public final void dispose() {
                Function2 function22 = function2;
                synchronized (TWG.A08) {
                    TWG.A02 = AbstractC12100Xa.A0r(TWG.A02, function22);
                }
            }
        };
    }

    public static final Snapshot A02() {
        return (Snapshot) TWG.A05.A01();
    }

    public static final Snapshot A03(Snapshot snapshot) {
        if (snapshot instanceof S5I) {
            S5I s5i = (S5I) snapshot;
            if (s5i.A02 == Thread.currentThread().getId()) {
                s5i.A00 = null;
                return snapshot;
            }
        }
        if (snapshot instanceof S5L) {
            S5L s5l = (S5L) snapshot;
            if (s5l.A01 == Thread.currentThread().getId()) {
                s5l.A00 = null;
                return snapshot;
            }
        }
        Snapshot snapshotA01 = TWG.A01(snapshot, null, false);
        C58531TMa c58531TMa = TWG.A05;
        c58531TMa.A01();
        c58531TMa.A02(snapshotA01);
        return snapshotA01;
    }

    public static final Object A04(Function0 function0, Function1 function1) {
        Snapshot s5i;
        if (function1 == null) {
            return function0.invoke();
        }
        C58531TMa c58531TMa = TWG.A05;
        Snapshot snapshot = (Snapshot) c58531TMa.A01();
        if (snapshot instanceof S5I) {
            S5I s5i2 = (S5I) snapshot;
            if (s5i2.A02 == Thread.currentThread().getId()) {
                Function1 function12 = s5i2.A00;
                Function1 function13 = s5i2.A01;
                try {
                    s5i2.A00 = TWG.A0C(function1, function12, true);
                    s5i2.A01 = function13;
                    return function0.invoke();
                } finally {
                    s5i2.A00 = function12;
                    s5i2.A01 = function13;
                }
            }
        }
        if (snapshot == null || (snapshot instanceof S5M)) {
            s5i = new S5I(snapshot instanceof S5M ? (S5M) snapshot : null, function1, null, true, false);
        } else {
            s5i = snapshot.A05(function1);
        }
        try {
            Snapshot snapshotA00 = C58531TMa.A00(c58531TMa, s5i);
            try {
                return function0.invoke();
            } finally {
                c58531TMa.A02(snapshotA00);
            }
        } finally {
            s5i.A0A();
        }
    }

    public static final void A05() {
        boolean z;
        synchronized (TWG.A08) {
            C2JQ c2jqA0K = TWG.A06.A0K();
            z = false;
            if (c2jqA0K != null) {
                if (c2jqA0K.A01 != 0) {
                    z = true;
                }
            }
        }
        if (z) {
            TWG.A0A(TWG.A09);
        }
    }

    public static final void A06(Snapshot snapshot, Snapshot snapshot2, Function1 function1) {
        if (snapshot != snapshot2) {
            TWG.A05.A02(snapshot);
            snapshot2.A0A();
        } else if (snapshot instanceof S5I) {
            ((S5I) snapshot).A00 = function1;
        } else {
            if (!(snapshot instanceof S5L)) {
                throw C18P.A0d(snapshot, "Non-transparent snapshot was reused: ", AnonymousClass001.A0k());
            }
            ((S5L) snapshot).A00 = function1;
        }
    }
}
