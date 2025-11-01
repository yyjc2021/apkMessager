package p000X;

import android.content.Intent;
import android.util.Log;

/* renamed from: X.0T4, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0T4 extends C0T3 {
    public boolean A06() {
        return false;
    }

    @Override // p000X.C0T3
    public C0T2 A04() {
        try {
            final C0T2 c0t2A04 = super.A04();
            if (c0t2A04 != null) {
                c0t2A04.getIntent();
                if (A06()) {
                    return new C0T2() { // from class: X.0JI
                        @Override // p000X.C0T2
                        public void AH6() {
                            try {
                                c0t2A04.AH6();
                            } catch (IllegalArgumentException e) {
                                String message = e.getMessage();
                                if (message == null || !message.contains("Given work is not active")) {
                                    throw e;
                                }
                                Log.e("CustomJobIntentService", "Captured a \"Given work is not active\"", e);
                            }
                        }

                        @Override // p000X.C0T2
                        public Intent getIntent() {
                            return c0t2A04.getIntent();
                        }
                    };
                }
            }
            return c0t2A04;
        } catch (SecurityException e) {
            Log.e("CustomJobIntentService", AbstractC10760Rg.A0Z("Captured a failure for ", AnonymousClass001.A0X(this)), e);
            return null;
        }
    }
}
