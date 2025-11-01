package p000X;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contactstab.intf.FriendsSubTabTag;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* loaded from: classes7.dex */
public final class EEB extends C0X6 {
    public int A00;
    public final ImmutableList A01;
    public final boolean[] A02;
    public final C0X0 A03;
    public final FbUserSession A04;
    public final B3U A05;
    public final C30212EDh A06;
    public final HT1 A07;

    public EEB(C0X0 c0x0, FbUserSession fbUserSession, C30212EDh c30212EDh, ImmutableList immutableList) {
        super(c0x0);
        this.A07 = (HT1) ECG.A0p();
        this.A00 = -1;
        this.A04 = fbUserSession;
        this.A01 = immutableList;
        this.A06 = c30212EDh;
        this.A03 = c0x0;
        this.A02 = new boolean[immutableList.size()];
        this.A05 = new B3U();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C0X5
    public CharSequence A0C(int i) {
        return this.A07.getString(((FriendsSubTabTag) this.A01.get(i)).nameResId);
    }

    @Override // p000X.C0X5
    public int A0D() {
        return this.A01.size();
    }

    @Override // p000X.C0X5
    public int A0E(Object obj) {
        if (!(obj instanceof B3U)) {
            return this.A01.indexOf(((EWK) obj).A1X());
        }
        boolean[] zArr = this.A02;
        int i = this.A00;
        if (zArr[i]) {
            return -2;
        }
        return i;
    }

    @Override // p000X.C0X6, p000X.C0X5
    public Object A0F(ViewGroup viewGroup, int i) {
        if (!this.A02[i]) {
            return this.A05;
        }
        Object objA0F = super.A0F(viewGroup, i);
        if (i != this.A00) {
            return objA0F;
        }
        super.A0G(viewGroup, objA0F, i);
        return objA0F;
    }

    @Override // p000X.C0X6, p000X.C0X5
    public void A0G(ViewGroup viewGroup, Object obj, int i) {
        if (this.A00 != i) {
            this.A00 = i;
            if (i >= 0) {
                boolean[] zArr = this.A02;
                if (!zArr[i]) {
                    zArr[i] = true;
                    A06();
                    return;
                }
            }
            super.A0G(viewGroup, obj, i);
        }
    }

    @Override // p000X.C0X6, p000X.C0X5
    public void A0H(ViewGroup viewGroup, Object obj, int i) {
        super.A0H(viewGroup, obj, i);
        if (obj instanceof B3U) {
            C0A7 c0a7A0F = ECF.A0F(this.A03);
            c0a7A0F.A0L((Fragment) obj);
            c0a7A0F.A07();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C0X6
    public long A0J(int i) {
        if (this.A02[i]) {
            return ((FriendsSubTabTag) this.A01.get(i)).ordinal();
        }
        return -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C0X6
    public Fragment A0K(int i) {
        C30212EDh c30212EDh = this.A06;
        FriendsSubTabTag friendsSubTabTag = (FriendsSubTabTag) this.A01.get(i);
        Map map = c30212EDh.A00.A1G;
        if (map.get(friendsSubTabTag) != null) {
            return (Fragment) map.get(friendsSubTabTag);
        }
        EE4 ee4 = new EE4();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putSerializable("friends_sub_tab_tag", friendsSubTabTag);
        ee4.setArguments(bundleA0G);
        return ee4;
    }
}
