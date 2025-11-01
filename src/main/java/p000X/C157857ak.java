package p000X;

import android.view.KeyEvent;

/* renamed from: X.7ak */
/* loaded from: classes4.dex */
public final class C157857ak {
    public long A00;
    public JNF A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final C273418w A05 = AbstractC93734aB.A0d();

    public static final void A00(KeyEvent keyEvent, C157857ak c157857ak) {
        boolean zA1O = AnonymousClass001.A1O(keyEvent.getAction());
        if (24 == keyEvent.getKeyCode()) {
            c157857ak.A04 = zA1O;
        } else if (25 == keyEvent.getKeyCode()) {
            c157857ak.A03 = zA1O;
        }
    }
}
