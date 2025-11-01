package p000X;

import android.content.Intent;
import com.facebook.base.activity.FbFragmentActivity;
import java.util.List;

/* renamed from: X.M1g, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46442M1g extends AbstractC159237dJ {

    /* renamed from: $t */
    public final int f2785$t;
    public final Object A00;

    public C46442M1g(Object obj, int i) {
        this.f2785$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC159237dJ, p000X.C4H4
    public void C0a(AbstractC48312Ay abstractC48312Ay) {
        switch (this.f2785$t) {
            case 0:
            case 2:
                C24750yX.A0G(abstractC48312Ay, 0);
                break;
            case 1:
                break;
            default:
                return;
        }
        ((FbFragmentActivity) this.A00).finish();
    }

    @Override // p000X.AbstractC159237dJ, p000X.C4H4
    public void onActivityResult(int i, int i2, Intent intent) {
        if (3 - this.f2785$t == 0 && i == 1337) {
            C44887LAf c44887LAf = (C44887LAf) this.A00;
            AbstractC48312Ay abstractC48312Ay = (AbstractC48312Ay) c44887LAf.A02;
            if (abstractC48312Ay.mIsCreated) {
                AbstractC48312Ay.A07(this, abstractC48312Ay);
            } else {
                synchronized (abstractC48312Ay.mOnCreateLock) {
                    if (abstractC48312Ay.mIsCreated) {
                        AbstractC48312Ay.A07(this, abstractC48312Ay);
                    } else {
                        List list = abstractC48312Ay.mPendingListeners;
                        if (list != null) {
                            list.remove(this);
                        }
                    }
                }
            }
            if (i2 == -1) {
                C44887LAf.A00(intent, c44887LAf);
            }
        }
    }
}
