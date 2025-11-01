package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.user.model.UserKey;
import com.facebook.user.tiles.UserTileView;

/* renamed from: X.9PQ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9PQ extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public UserKey A01;

    public C9PQ() {
        super("CoPresenceHeadComponent");
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QG();
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C9QG c9qg = (C9QG) AbstractC165617oR.A0K(c41681s6);
        UserTileView userTileView = (UserTileView) obj;
        UserKey userKey = this.A01;
        A6W a6w = c9qg.A00;
        AbstractC93764aE.A0k(1, userTileView, userKey, a6w);
        userTileView.A03(C53512a1.A03(userKey));
        if (a6w.A00 == null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(30, 10);
            a6w.A00 = valueAnimatorOfInt;
            if (valueAnimatorOfInt != null) {
                valueAnimatorOfInt.setDuration(2500L);
            }
            ValueAnimator valueAnimator = a6w.A00;
            if (valueAnimator != null) {
                valueAnimator.setRepeatCount(-1);
            }
            ValueAnimator valueAnimator2 = a6w.A00;
            if (valueAnimator2 != null) {
                valueAnimator2.setRepeatMode(2);
            }
            ValueAnimator valueAnimator3 = a6w.A00;
            if (valueAnimator3 != null) {
                valueAnimator3.setInterpolator(new AccelerateDecelerateInterpolator());
            }
            ValueAnimator valueAnimator4 = a6w.A00;
            if (valueAnimator4 != null) {
                C0ID.A00(valueAnimator4);
            }
            ValueAnimator valueAnimator5 = a6w.A00;
            if (valueAnimator5 != null) {
                valueAnimator5.addUpdateListener(a6w);
            }
        }
        a6w.A01 = userTileView;
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        View view = (View) obj;
        C24750yX.A0G(view, 1);
        view.setElevation(0.0f);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        A6W a6w = ((C9QG) AbstractC165617oR.A0K(c41681s6)).A00;
        C24750yX.A0G(a6w, 4);
        ValueAnimator valueAnimator = a6w.A00;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        a6w.A00 = null;
        a6w.A01 = null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C9QG) abstractC64162vT).A00 = new A6W();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C9PQ c9pq = (C9PQ) c1gb;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c9pq.A00;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                UserKey userKey = this.A01;
                UserKey userKey2 = c9pq.A01;
                if (userKey != null) {
                    if (!userKey.equals(userKey2)) {
                        return false;
                    }
                } else if (userKey2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new UserTileView(context, true, C53612aB.A0C, C53472Zx.A0U, null, false, 0.0f, 0, null);
    }
}
