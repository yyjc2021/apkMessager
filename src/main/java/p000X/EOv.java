package p000X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.widget.tile.MontageTileView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EOv extends C4K7 {
    public FbUserSession A00;
    public C1CI A01;
    public G88 A02;
    public C32999Fgz A03;
    public MigColorScheme A04;

    private final int A00(int i) {
        MontageBucketPreview montageBucketPreviewA02;
        C32999Fgz c32999Fgz = this.A03;
        return ((c32999Fgz == null || (montageBucketPreviewA02 = c32999Fgz.A02(0)) == null || !montageBucketPreviewA02.A0D) && i != 0) ? i - 1 : i;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0067 A[PHI: r2
      0x0067: PHI (r2v2 java.lang.String) = (r2v7 java.lang.String), (r2v8 java.lang.String) binds: [B:78:0x0065, B:76:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00be  */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        MontageBucketPreview montageBucketPreviewA02;
        boolean z;
        String strA0z;
        boolean z2;
        int i2;
        C24750yX.A0G(c44c, 0);
        int i3 = c44c.A01;
        if (i3 != 1) {
            if (i3 == 2) {
                i2 = 2132027292;
            } else if (i3 == 3) {
                i2 = 2132027291;
            } else if (i3 != 4) {
                return;
            }
            View view = c44c.A0I;
            C24750yX.A0K(view, AbstractC36434HSp.A00(0));
            ((TextView) view).setText(i2);
            return;
        }
        C32999Fgz c32999Fgz = this.A03;
        if (c32999Fgz == null || (montageBucketPreviewA02 = c32999Fgz.A02(A00(i))) == null) {
            return;
        }
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 1);
        View view2 = c44c.A0I;
        C24750yX.A0K(view2, "null cannot be cast to non-null type com.facebook.messaging.montage.list.MontageListItemView");
        FFc fFc = (FFc) view2;
        MontageBucketPreview montageBucketPreview = fFc.A08;
        if (montageBucketPreview != null) {
            fFc.A0B.CpB(fFc.A0A, montageBucketPreview.A06);
        }
        UserKey userKey = montageBucketPreviewA02.A06;
        fFc.A0B.A6w(fFc.A0A, userKey);
        fFc.A08 = montageBucketPreviewA02;
        MontageTileView montageTileView = fFc.A09;
        MontageCard montageCard = montageBucketPreviewA02.A04;
        boolean z3 = montageBucketPreviewA02.A0B;
        if (z3) {
            z = montageBucketPreviewA02.A0D ? false : true;
        }
        montageTileView.A0U(fbUserSession, montageCard, z, true);
        MontageUser montageUser = montageCard.A08;
        if (montageUser != null) {
            strA0z = montageUser.A02;
            if (strA0z == null) {
                User userA00 = ((C48332Ba) C1C7.A05(fbUserSession, 65744)).A00(userKey);
                if (userA00 != null) {
                    strA0z = AbstractC22353AkE.A0z(userA00);
                }
            }
            fFc.A03.setText(strA0z);
            fFc.setContentDescription(AbstractC93744aC.A0l(fFc.getContext().getResources(), strA0z, z3 ? 2132027346 : 2132027285));
            fFc.A04.setText(fFc.A06.A0U(C0RG.A0M, montageCard.A05));
            FFc.A00(fFc);
            ImageView imageView = fFc.A01;
            z2 = montageBucketPreviewA02.A0D;
            int i4 = C01892.msgr_montage_item_cta_chat;
            if (z2) {
                i4 = C01892.msgr_montage_list_compose_icon;
            }
            imageView.setImageResource(i4);
            fFc.A02.setText(z2 ? 2132027289 : 2132027290);
        }
        strA0z = "";
        if (AbstractC18130li.A0Q(strA0z)) {
        }
        fFc.A03.setText(strA0z);
        fFc.setContentDescription(AbstractC93744aC.A0l(fFc.getContext().getResources(), strA0z, z3 ? 2132027346 : 2132027285));
        fFc.A04.setText(fFc.A06.A0U(C0RG.A0M, montageCard.A05));
        FFc.A00(fFc);
        ImageView imageView2 = fFc.A01;
        z2 = montageBucketPreviewA02.A0D;
        int i42 = C01892.msgr_montage_item_cta_chat;
        if (z2) {
        }
        imageView2.setImageResource(i42);
        fFc.A02.setText(z2 ? 2132027289 : 2132027290);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00bf  */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        View view;
        MigColorScheme migColorScheme;
        C24750yX.A0G(viewGroup, 0);
        if (i == 0) {
            Context contextA0B = AbstractC93734aB.A0B(viewGroup);
            MigColorScheme migColorScheme2 = this.A04;
            FFY ffy = new FFY(contextA0B);
            ffy.setOrientation(0);
            ffy.setGravity(16);
            ffy.A0E(C01932._name_removed__res_0x7f1e04a5);
            TextView textViewA08 = ECG.A08(ffy, R.id._name_removed__res_0x7f0b120b);
            textViewA08.setText(2132027611);
            TextView textViewA082 = ECG.A08(ffy, R.id._name_removed__res_0x7f0b13f3);
            textViewA082.setText(2132027612);
            if (migColorScheme2 != null) {
                AbstractC22355AkG.A16(textViewA08, migColorScheme2);
                ECG.A1B(textViewA082, migColorScheme2);
            }
            ffy.setMinimumHeight(ffy.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002a));
            ffy.setBackground((Drawable) C0DE.A09(AbstractC93734aB.A0B(ffy), android.R.attr.selectableItemBackground).mo10or(new ColorDrawable(0)));
            view = ffy;
        } else if (i == 1) {
            Context contextA0B2 = AbstractC93734aB.A0B(viewGroup);
            migColorScheme = this.A04;
            C1CI c1ci = this.A01;
            C24750yX.A0G(c1ci, 3);
            FFc fFc = new FFc(contextA0B2);
            fFc.A05 = c1ci;
            fFc.A0B = (C46M) C272118f.A01(65608);
            fFc.A06 = (C78543ks) C272118f.A01(82004);
            fFc.A0A = new C32307FAj(contextA0B2, fFc);
            fFc.setOrientation(0);
            fFc.setGravity(16);
            fFc.setClipChildren(false);
            fFc.A0E(C01932._name_removed__res_0x7f1e04a6);
            fFc.setMinimumHeight(fFc.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002a));
            fFc.setBackground((Drawable) C0DE.A09(AbstractC93734aB.A0B(fFc), android.R.attr.selectableItemBackground).mo10or(new ColorDrawable(0)));
            fFc.A09 = (MontageTileView) AbstractC07540Bh.A02(fFc, R.id._name_removed__res_0x7f0b0eb8);
            TextView textViewA083 = ECG.A08(fFc, R.id._name_removed__res_0x7f0b120b);
            fFc.A03 = textViewA083;
            TextView textViewA084 = ECG.A08(fFc, R.id._name_removed__res_0x7f0b13f3);
            fFc.A04 = textViewA084;
            fFc.A01 = (ImageView) AbstractC07540Bh.A02(fFc, R.id._name_removed__res_0x7f0b060a);
            fFc.A02 = ECG.A08(fFc, R.id._name_removed__res_0x7f0b060d);
            ViewGroup viewGroup2 = (ViewGroup) AbstractC07540Bh.A02(fFc, R.id._name_removed__res_0x7f0b0608);
            fFc.A00 = viewGroup2;
            if (migColorScheme != null) {
                AbstractC22355AkG.A16(textViewA083, migColorScheme);
                ECG.A1B(textViewA084, migColorScheme);
            }
            ViewOnClickListenerC34510Gai.A01(viewGroup2, fFc, 65);
            fFc.setOnClickListener(new ViewOnClickListenerC34477Ga7());
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ECG.A1A(fFc, -1, -2);
            view = fFc;
        } else if (i == 2 || i == 3) {
            View viewInflate = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e04a7, viewGroup, false);
            C24750yX.A0K(viewInflate, AbstractC36434HSp.A00(0));
            TextView textView = (TextView) viewInflate;
            MigColorScheme migColorScheme3 = this.A04;
            view = textView;
            if (migColorScheme3 != null) {
                ECG.A1B(textView, migColorScheme3);
                view = textView;
            }
        } else {
            if (i != 4) {
                throw C18O.A0V("Unknown view type: ", i);
            }
            Context contextA0B22 = AbstractC93734aB.A0B(viewGroup);
            migColorScheme = this.A04;
            C1CI c1ci2 = this.A01;
            C24750yX.A0G(c1ci2, 3);
            FFc fFc2 = new FFc(contextA0B22);
            fFc2.A05 = c1ci2;
            fFc2.A0B = (C46M) C272118f.A01(65608);
            fFc2.A06 = (C78543ks) C272118f.A01(82004);
            fFc2.A0A = new C32307FAj(contextA0B22, fFc2);
            fFc2.setOrientation(0);
            fFc2.setGravity(16);
            fFc2.setClipChildren(false);
            fFc2.A0E(C01932._name_removed__res_0x7f1e04a6);
            fFc2.setMinimumHeight(fFc2.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002a));
            fFc2.setBackground((Drawable) C0DE.A09(AbstractC93734aB.A0B(fFc2), android.R.attr.selectableItemBackground).mo10or(new ColorDrawable(0)));
            fFc2.A09 = (MontageTileView) AbstractC07540Bh.A02(fFc2, R.id._name_removed__res_0x7f0b0eb8);
            TextView textViewA0832 = ECG.A08(fFc2, R.id._name_removed__res_0x7f0b120b);
            fFc2.A03 = textViewA0832;
            TextView textViewA0842 = ECG.A08(fFc2, R.id._name_removed__res_0x7f0b13f3);
            fFc2.A04 = textViewA0842;
            fFc2.A01 = (ImageView) AbstractC07540Bh.A02(fFc2, R.id._name_removed__res_0x7f0b060a);
            fFc2.A02 = ECG.A08(fFc2, R.id._name_removed__res_0x7f0b060d);
            ViewGroup viewGroup22 = (ViewGroup) AbstractC07540Bh.A02(fFc2, R.id._name_removed__res_0x7f0b0608);
            fFc2.A00 = viewGroup22;
            if (migColorScheme != null) {
            }
            ViewOnClickListenerC34510Gai.A01(viewGroup22, fFc2, 65);
            fFc2.setOnClickListener(new ViewOnClickListenerC34477Ga7());
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ECG.A1A(fFc2, -1, -2);
            view = fFc2;
        }
        G88 g88 = this.A02;
        List list = C44C.A0J;
        C18P.A1I(view, g88);
        EP4 ep4 = new EP4(view);
        ep4.A00 = g88;
        if (view instanceof FFc) {
            ((FFc) view).A07 = ep4;
        } else if (view instanceof FFY) {
            ViewOnClickListenerC34510Gai.A01(view, ep4, 63);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ep4;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        MontageBucketPreview montageBucketPreviewA02;
        C32999Fgz c32999Fgz = this.A03;
        if (c32999Fgz == null) {
            return 1;
        }
        int iA00 = c32999Fgz.A00();
        C32999Fgz c32999Fgz2 = this.A03;
        int i = 0;
        if (c32999Fgz2 != null && (montageBucketPreviewA02 = c32999Fgz2.A02(0)) != null && montageBucketPreviewA02.A0D) {
            i = 1;
        }
        return iA00 + (i ^ 1);
    }

    @Override // p000X.C4K7
    public long getItemId(int i) {
        int itemViewType = getItemViewType(i);
        if (this.A03 == null || !(itemViewType == 1 || itemViewType == 4)) {
            return itemViewType;
        }
        int iA00 = A00(i);
        C32999Fgz c32999Fgz = this.A03;
        C24750yX.A0F(c32999Fgz);
        MontageBucketPreview montageBucketPreviewA02 = c32999Fgz.A02(iA00);
        if (montageBucketPreviewA02 != null) {
            return montageBucketPreviewA02.A03.A00;
        }
        throw C18O.A0V("Couldn't find montage at adapter position ", iA00);
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        int i2;
        MontageBucketPreview montageBucketPreviewA02;
        C32999Fgz c32999Fgz = this.A03;
        boolean zA1V = false;
        if (c32999Fgz != null && (montageBucketPreviewA02 = c32999Fgz.A02(0)) != null) {
            zA1V = AbstractC165627oS.A1V(montageBucketPreviewA02.A0D ? 1 : 0);
        }
        if (i == 0 && !zA1V) {
            return 0;
        }
        if (this.A03 == null) {
            throw AnonymousClass001.A0O();
        }
        int iA00 = A00(i);
        C32999Fgz c32999Fgz2 = this.A03;
        if (c32999Fgz2 != null) {
            if (c32999Fgz2.A02.isEmpty()) {
                i2 = -1;
            } else {
                MontageBucketPreview montageBucketPreview = c32999Fgz2.A00;
                i2 = 1;
                if (montageBucketPreview == null) {
                    i2 = 0;
                }
            }
            if (iA00 == i2) {
                return 2;
            }
        }
        C32999Fgz c32999Fgz3 = this.A03;
        if (c32999Fgz3 != null && iA00 == c32999Fgz3.A01()) {
            return 3;
        }
        C32999Fgz c32999Fgz4 = this.A03;
        MontageBucketPreview montageBucketPreviewA022 = c32999Fgz4 != null ? c32999Fgz4.A02(iA00) : null;
        C24750yX.A0F(montageBucketPreviewA022);
        return montageBucketPreviewA022.A0D ? 1 : 4;
    }
}
