package p000X;

import android.view.MotionEvent;
import android.view.ViewGroup;
import java.util.Set;

/* renamed from: X.TlM, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59277TlM implements C4ZV {
    public float A00;
    public TBH A01;
    public TGP A02;
    public Set A03;
    public boolean A04;
    public float A05;
    public float A06;

    @Override // p000X.C4ZV
    public Set BHx() {
        return this.A03;
    }

    @Override // p000X.C4ZV
    public boolean C9m(MotionEvent motionEvent) {
        Set setA00;
        EnumC56753SUn enumC56753SUn;
        float rawX = motionEvent.getRawX();
        this.A05 = rawX;
        int action = motionEvent.getAction();
        if (action == 0) {
            TBH tbh = this.A01;
            C58424TEs c58424TEs = tbh.A00.A01;
            if (c58424TEs == null || (setA00 = c58424TEs.A00()) == null) {
                setA00 = C18170lm.A00;
            }
            D5I(setA00);
            this.A06 = rawX - TLN.A00(tbh.A00);
        } else if (action == 2) {
            float f = rawX - this.A06;
            Set set = this.A03;
            C24750yX.A0G(set, 1);
            if (f > 0.0f) {
                enumC56753SUn = EnumC56753SUn.A02;
            } else if (f < 0.0f) {
                enumC56753SUn = EnumC56753SUn.A03;
            }
            if (set.contains(enumC56753SUn) && Float.compare(Math.abs(f), this.A00) > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.C4ZV
    public boolean Cae(MotionEvent motionEvent, ViewGroup viewGroup) throws Throwable {
        this.A05 = motionEvent.getRawX();
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                if (!this.A04) {
                    this.A04 = true;
                    this.A02.A00();
                }
                this.A02.A02(viewGroup, this.A05 - this.A06);
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        this.A02.A01(viewGroup, 0.0f);
        this.A04 = false;
        return false;
    }

    @Override // p000X.C4ZV
    public void D5I(Set set) {
        C24750yX.A0G(set, 0);
        this.A03 = set;
    }
}
