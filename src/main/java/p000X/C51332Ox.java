package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2Ox */
/* loaded from: classes2.dex */
public final class C51332Ox implements InterfaceC78183kB {
    public final Uri A00;
    public final PicSquare A01;
    public final C51182Of A02;
    public final EnumC51172Oe A03;
    public final ImmutableList A04;
    public final ImmutableList A05;
    public final ImmutableList A06;
    public final Integer A07;
    public final String A08;
    public final boolean A09;
    public final boolean A0A;
    public final Uri A0B;
    public final ImmutableList A0C;

    public C51332Ox(Uri uri, Uri uri2, PicSquare picSquare, C51182Of c51182Of, EnumC51172Oe enumC51172Oe, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, Integer num, String str, boolean z, boolean z2) {
        ImmutableList immutableListBuild;
        this.A02 = c51182Of;
        this.A00 = uri;
        this.A0B = uri2;
        this.A01 = picSquare;
        this.A05 = immutableList;
        this.A09 = z;
        this.A06 = immutableList2;
        this.A03 = enumC51172Oe;
        this.A04 = immutableList3;
        this.A0A = z2;
        this.A07 = num;
        this.A08 = str;
        if (c51182Of == null && uri == null) {
            throw AnonymousClass001.A0P("userTileViewLogic or singleImageUri should not be NULL");
        }
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (c51182Of != null) {
            ImmutableList.Builder builder = ImmutableList.builder();
            C48332Ba c48332Ba = (C48332Ba) C1C7.A04(fbUserSessionA06, 65744);
            C4GG it = immutableList2.iterator();
            while (it.hasNext()) {
                User userA00 = c48332Ba.A00((UserKey) it.next());
                if (userA00 != null && userA00.A04() != null) {
                    builder.add((Object) userA00.A04());
                }
            }
            immutableListBuild = builder.build();
        } else {
            immutableListBuild = null;
        }
        this.A0C = immutableListBuild;
    }

    @Override // p000X.C4Lg
    public String AkC() {
        ImmutableList immutableList = this.A04;
        if (immutableList.isEmpty()) {
            return null;
        }
        return (String) C18N.A0p(immutableList);
    }

    @Override // p000X.C4Lg
    public ImmutableList AkD() {
        return this.A04;
    }

    @Override // p000X.InterfaceC78183kB
    public Uri Anu(int i, int i2, int i3) {
        if (i >= 0) {
            ImmutableList immutableList = this.A06;
            if (i < immutableList.size() && ((this.A00 == null || i != 0) && this.A02 != null)) {
                immutableList.get(i);
                return null;
            }
        }
        return null;
    }

    @Override // p000X.C4Lg
    public int B2h() {
        if (this.A09) {
            return 0;
        }
        if (this.A00 != null || this.A01 != null) {
            return 1;
        }
        ImmutableList immutableList = this.A06;
        if (immutableList.isEmpty()) {
            immutableList = this.A05;
        }
        return immutableList.size();
    }

    @Override // p000X.C4Lg
    public PicSquare B5X() {
        return this.A01;
    }

    @Override // p000X.C4Lg
    public InterfaceC76023eN B7i() {
        return null;
    }

    @Override // p000X.InterfaceC78183kB
    public String B90() {
        return this.A08;
    }

    @Override // p000X.C4Lg
    public EnumC51172Oe BJY() {
        return this.A03;
    }

    @Override // p000X.C4Lg
    public Integer BJa() {
        return this.A07;
    }

    @Override // p000X.C4Lg
    public int BJu() {
        return 0;
    }

    @Override // p000X.InterfaceC78183kB
    public ImmutableList BMH(int i, int i2) {
        AbstractCollection c36721iF;
        ImmutableList immutableListM411of;
        Preconditions.checkArgument(B2h() > 0);
        Uri uri = this.A00;
        if (uri != null) {
            c36721iF = new ArrayList();
            c36721iF.add(uri);
            Uri uri2 = this.A0B;
            if (uri2 != null) {
                c36721iF.add(uri2);
            }
        } else {
            C51182Of c51182Of = this.A02;
            if (c51182Of == null) {
                throw AnonymousClass001.A0P("mUserTileViewLogic should not be NULL, if mSingleImageUri is NULL");
            }
            PicSquare picSquare = this.A01;
            if (picSquare != null) {
                Uri uriA03 = c51182Of.A03(C53512a1.A05(picSquare), i, i2);
                if (uriA03 == null) {
                    uriA03 = Uri.EMPTY;
                }
                immutableListM411of = ImmutableList.m411of((Object) uriA03);
                C24750yX.A0C(immutableListM411of);
                return immutableListM411of;
            }
            ImmutableList immutableList = this.A06;
            if (immutableList.isEmpty()) {
                return this.A05;
            }
            c36721iF = new C36721iF(new C62552sP((Function1) new C61832rD(this, i, i2, 0), 9), immutableList);
        }
        immutableListM411of = ImmutableList.copyOf((Collection) c36721iF);
        C24750yX.A0C(immutableListM411of);
        return immutableListM411of;
    }

    @Override // p000X.C4Lg
    public ImmutableList BMX() {
        return this.A06;
    }

    @Override // p000X.C4Lg
    public boolean Bbr() {
        return this.A00 != null;
    }

    @Override // p000X.C4Lg
    public boolean D9G() {
        return this.A0A;
    }

    public boolean equals(Object obj) {
        if (!AbstractC82813sk.A00(this, obj)) {
            return false;
        }
        ImmutableList immutableList = this.A0C;
        if (obj != null) {
            return C24750yX.areEqual(immutableList, ((C51332Ox) obj).A0C);
        }
        throw AnonymousClass001.A0O();
    }

    public int hashCode() {
        int iA03 = C0CV.A03(this.A02, this.A00, null, this.A01, Boolean.valueOf(this.A09));
        int iA032 = C0CV.A03(this.A06, Integer.valueOf(this.A03.ordinal()), this.A04, 0, this.A07);
        String str = this.A08;
        return ((((iA03 + 31) * 31) + iA032) * 31) + (str != null ? str.hashCode() : 0) + 31;
    }

    public String toString() {
        String str;
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("mSingleImageUri", this.A00);
        stringHelper.add("mBackgroundPictureUri", this.A0B);
        stringHelper.add("mSingleImageFallbackUri", (Object) null);
        stringHelper.add("mPicSquare", this.A01);
        stringHelper.add("mOnlyShowPlaceholder", this.A09);
        stringHelper.add("mTileUserKeys", this.A06);
        stringHelper.add("mTileUris", this.A05);
        stringHelper.add("mTileBadge", this.A03);
        stringHelper.add("mDisplayNames", this.A04);
        stringHelper.add("mTintColor", 0);
        stringHelper.add("mUsersProfilePicState", this.A0C);
        switch (this.A07.intValue()) {
            case 1:
                str = "MONTAGE_UNREAD";
                break;
            case 2:
                str = "MONTAGE_READ";
                break;
            default:
                str = "NONE";
                break;
        }
        stringHelper.add("mTileRing", str);
        stringHelper.add("mRecentlyActiveBadgeText", this.A08);
        return C24750yX.A03(stringHelper);
    }
}
