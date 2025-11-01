package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.messaging.montage.model.art.ArtCategoryItem;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.ArtPickerSection;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.HsI */
/* loaded from: classes8.dex */
public final class C37523HsI extends C4K7 {
    public int A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public EnumC39923Ix6 A07;
    public JYI A08;
    public JN9 A09;
    public ArtPickerSection A0A;
    public boolean A0B;

    public static int A00(C37523HsI c37523HsI) {
        if (c37523HsI.A0A == null) {
            return 0;
        }
        int itemCount = ((c37523HsI.getItemCount() / 2) / A01(c37523HsI)) * A01(c37523HsI);
        JYI jyi = c37523HsI.A08;
        return (jyi == null || !jyi.A08) ? itemCount : itemCount + 1;
    }

    public static int A01(C37523HsI c37523HsI) {
        ArtPickerSection artPickerSection = c37523HsI.A0A;
        if (artPickerSection == null) {
            return 1;
        }
        int size = artPickerSection.A01.size();
        JYI jyi = c37523HsI.A08;
        Preconditions.checkNotNull(jyi);
        return size + (!jyi.A04 ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private BaseItem A02(int i) {
        Preconditions.checkNotNull(this.A0A);
        Preconditions.checkNotNull(this.A08);
        int iA01 = i % A01(this);
        ImmutableList immutableList = this.A0A.A01;
        if (!this.A08.A04) {
            iA01--;
        }
        return (BaseItem) immutableList.get(iA01);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x005c  */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0I(C44C c44c, List list, int i) {
        if (list == null || list.isEmpty()) {
            Bro(c44c, i);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == EnumC39719Ito.A01 && getItemViewType(i) != 0) {
                BaseItem baseItemA02 = A02(i);
                Preconditions.checkNotNull(baseItemA02);
                if (baseItemA02 instanceof EffectItem) {
                    C0M4 c0m4 = this.A03;
                    C41753Jmy.A00((C41753Jmy) c0m4.get());
                    if (C18N.A1X(C1CO.A08(), 36320004391583624L)) {
                        C39199Iix c39199Iix = (C39199Iix) c44c.A0I;
                        if (((EffectItem) baseItemA02).A10) {
                            boolean z = ((C41753Jmy) c0m4.get()).A02();
                            c39199Iix.A06.setVisibility(z ? 0 : 8);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00ae  */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bro(C44C c44c, int i) throws Resources.NotFoundException {
        String string;
        int i2;
        Uri uri;
        JN9 jn9;
        CircularArtPickerView circularArtPickerView;
        ArtCategoryItem artCategoryItem;
        C41865Jql c41865Jql;
        BaseItem baseItem;
        if (this.A07 != null) {
            c44c.A0I.setRotation(AbstractC36437HSs.A0K(r0));
        }
        View view = c44c.A0I;
        Resources resources = view.getResources();
        int itemViewType = getItemViewType(i);
        if (itemViewType == 0) {
            i2 = 2132027136;
        } else {
            if (itemViewType != 1) {
                string = null;
                if (itemViewType == 2) {
                    EffectItem effectItem = (EffectItem) A02(i);
                    if (effectItem != null && effectItem.A0G.ordinal() == 0) {
                        i2 = 2132027137;
                    }
                } else if (itemViewType == 4 && A02(i) != null) {
                    i2 = 2132027135;
                }
                view.setContentDescription(string);
                if (getItemViewType(i) != 0 || getItemViewType(i) == 3) {
                    this.A00 = i;
                }
                BaseItem baseItemA02 = A02(i);
                Preconditions.checkNotNull(baseItemA02);
                C39199Iix c39199Iix = (C39199Iix) view;
                int i3 = this.A00;
                c39199Iix.setTag(i3 != -1 ? AbstractC10760Rg.A0Z("CircularArtItem", String.valueOf(i - i3)) : "");
                if (!(baseItemA02 instanceof ArtCategoryItem) || (jn9 = this.A09) == null || (artCategoryItem = (circularArtPickerView = jn9.A00).A0L) == null || artCategoryItem != baseItemA02 || (c41865Jql = circularArtPickerView.A0E) == null || (baseItem = c41865Jql.A0J) == null) {
                    uri = baseItemA02.A01;
                    if (uri == null) {
                        uri = baseItemA02.A02;
                    }
                } else {
                    uri = baseItem.A01;
                    if (uri == null) {
                        uri = baseItem.A02;
                    }
                }
                c39199Iix.A0U(uri);
                c39199Iix.setTag(R.id._name_removed__res_0x7f0b0ed9, baseItemA02);
                c39199Iix.setTag(R.id._name_removed__res_0x7f0b0eda, this.A0A);
                if (baseItemA02 instanceof EffectItem) {
                    C0M4 c0m4 = this.A03;
                    C41753Jmy.A00((C41753Jmy) c0m4.get());
                    if (C18N.A1X(C1CO.A08(), 36320004391583624L)) {
                        if (((EffectItem) baseItemA02).A10) {
                            boolean z = ((C41753Jmy) c0m4.get()).A02();
                            c39199Iix.A06.setVisibility(z ? 0 : 8);
                        }
                    }
                    Context contextA00 = AbstractC272018e.A00();
                    FbUserSession fbUserSession = this.A01;
                    Integer num = C1C7.A00;
                    C1E6.A0C(this.A05, new HXI(5, c39199Iix, baseItemA02, this), ((AnonymousClass469) this.A02.get()).submit(new CallableC36777Hd7(4, this, baseItemA02, new C29931Lm(contextA00, fbUserSession, 114903))));
                    return;
                }
                return;
            }
            i2 = 2132027134;
        }
        string = resources.getString(i2);
        view.setContentDescription(string);
        if (getItemViewType(i) != 0) {
        }
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0072  */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C44C Byn(ViewGroup viewGroup, int i) {
        CustomFrameLayout c39199Iix;
        if (i == 0) {
            Context context = viewGroup.getContext();
            C24750yX.A0G(context, 1);
            C39185IiA c39185IiA = new C39185IiA(context, null, 0);
            c39185IiA.A0T(C01932._name_removed__res_0x7f1e01cb);
            c39185IiA.A00 = AbstractC36436HSr.A0P(c39185IiA, R.id._name_removed__res_0x7f0b07a1);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c39199Iix = c39185IiA;
        } else if (i == 1 || i == 2) {
            CallerContext callerContext = C39199Iix.A08;
            c39199Iix = new C39199Iix(viewGroup.getContext());
        } else if (i == 3) {
            Context context2 = viewGroup.getContext();
            C24750yX.A0G(context2, 1);
            CustomFrameLayout c39184Ii9 = new C39184Ii9(context2, null, 0);
            c39184Ii9.A0T(C01932._name_removed__res_0x7f1e0650);
            c39199Iix = c39184Ii9;
        } else if (i != 4) {
            if (i != 5) {
                throw AbstractC10760Rg.A03("Unknown viewtype: ", i);
            }
            CallerContext callerContext2 = C39199Iix.A08;
            Context context3 = viewGroup.getContext();
            C39199Iix c39199Iix2 = new C39199Iix(context3);
            EnumC131556Ha enumC131556Ha = EnumC131556Ha.A02;
            C24750yX.A0G(context3, 0);
            int i2 = enumC131556Ha.drawableResId;
            if (i2 != -1 && enumC131556Ha.drawable == null) {
                enumC131556Ha.drawable = context3.getDrawable(i2);
            }
            Drawable drawable = enumC131556Ha.drawable;
            ViewStub viewStub = (ViewStub) AbstractC07540Bh.A02(c39199Iix2, R.id._name_removed__res_0x7f0b0a11);
            View viewA02 = AbstractC07540Bh.A02(c39199Iix2, R.id._name_removed__res_0x7f0b014e);
            viewStub.setOnInflateListener(new ViewStubOnInflateListenerC42259K0q(drawable, c39199Iix2));
            viewStub.inflate();
            viewA02.setVisibility(8);
            c39199Iix2.A01 = true;
            c39199Iix = c39199Iix2;
        }
        return new EPC(c39199Iix);
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        JYI jyi;
        ArtPickerSection artPickerSection = this.A0A;
        if (artPickerSection == null || (jyi = this.A08) == null) {
            return 0;
        }
        if (jyi.A07) {
            return artPickerSection.A01.size();
        }
        return Integer.MAX_VALUE;
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        JYI jyi;
        if (this.A0A == null || (jyi = this.A08) == null) {
            return 3;
        }
        if (!jyi.A04 && i % A01(this) == 0) {
            return 0;
        }
        if (A02(i) instanceof EffectItem) {
            JYI jyi2 = this.A08;
            return (jyi2 != null && jyi2.A00 == EnumC39797Iv4.A04 && jyi2.A04 && i % A01(this) == 0) ? 5 : 2;
        }
        if (A02(i) instanceof ArtItem) {
            return 1;
        }
        return A02(i) instanceof ArtCategoryItem ? 4 : 3;
    }
}
