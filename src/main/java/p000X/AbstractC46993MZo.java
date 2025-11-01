package p000X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;

/* renamed from: X.MZo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC46993MZo {
    public Activity A00;
    public OZ3 A01;

    public final Activity A03() {
        Activity activity = this.A00;
        if (activity != null) {
            return activity;
        }
        C24750yX.A0O("_activity");
        throw C0RU.createAndThrow();
    }

    public Dialog A04(int i) {
        OZ3 oz3 = this.A01;
        if (oz3 != null) {
            return oz3.Byc(i);
        }
        C24750yX.A0O("proxy");
        throw C0RU.createAndThrow();
    }

    public void A05() {
        OZ3 oz3 = this.A01;
        if (oz3 == null) {
            C24750yX.A0O("proxy");
            throw C0RU.createAndThrow();
        }
        oz3.Bqw();
    }

    public void A06() {
        OZ3 oz3 = this.A01;
        if (oz3 == null) {
            C24750yX.A0O("proxy");
            throw C0RU.createAndThrow();
        }
        oz3.C0B();
    }

    public void A07() {
        OZ3 oz3 = this.A01;
        if (oz3 == null) {
            C24750yX.A0O("proxy");
            throw C0RU.createAndThrow();
        }
        oz3.CJS();
    }

    public void A08() {
        OZ3 oz3 = this.A01;
        if (oz3 == null) {
            C24750yX.A0O("proxy");
            throw C0RU.createAndThrow();
        }
        oz3.CW7();
    }

    public final void A09() {
        OZ3 oz3 = this.A01;
        if (oz3 == null) {
            C24750yX.A0O("proxy");
            throw C0RU.createAndThrow();
        }
        oz3.CQ9();
    }

    public void A0A(int i, int i2, Intent intent) {
        C24750yX.A0G(intent, 2);
        OZ3 oz3 = this.A01;
        if (oz3 == null) {
            C24750yX.A0O("proxy");
            throw C0RU.createAndThrow();
        }
        oz3.Bo7(i, i2, intent);
    }

    public void A0B() {
        OZ3 oz3 = this.A01;
        if (oz3 == null) {
            C24750yX.A0O("proxy");
            throw C0RU.createAndThrow();
        }
        oz3.CQh();
    }

    public void A0C() {
        OZ3 oz3 = this.A01;
        if (oz3 == null) {
            C24750yX.A0O("proxy");
            throw C0RU.createAndThrow();
        }
        oz3.CX5();
    }

    public void A0D(Bundle bundle) {
        OZ3 oz3 = this.A01;
        if (oz3 == null) {
            C24750yX.A0O("proxy");
            throw C0RU.createAndThrow();
        }
        oz3.Bnr(bundle);
    }
}
