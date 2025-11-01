package p000X;

import android.content.Context;
import androidx.lifecycle.MediatorLiveData;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.60S */
/* loaded from: classes4.dex */
public final class C60S extends MediatorLiveData {
    public boolean A00 = true;
    public boolean A01;
    public boolean A02;
    public final C4EQ A03;
    public final C4EQ A04;
    public final C60T A05;

    public C60S(Context context, FbUserSession fbUserSession, C4EQ c4eq, C4EQ c4eq2) {
        this.A03 = c4eq;
        this.A04 = c4eq2;
        this.A05 = new C60T(fbUserSession, context);
        setValue(C60U.A0A);
        addSource(c4eq, new C30186ECd(new C186618qK(this, 33), 2));
        addSource(c4eq2, new C30186ECd(new C186618qK(this, 34), 2));
    }

    @Override // androidx.lifecycle.LiveData
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.A05.A00((C60P) this.A03.getValue(), (C33901cz) this.A04.getValue());
    }

    @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.LiveData
    public void onActive() {
        super.onActive();
        this.A02 = true;
    }

    @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.LiveData
    public void onInactive() {
        super.onInactive();
        this.A02 = false;
    }
}
