package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Parcelable;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.iorg.common.upsell.model.PromoDataModel;
import com.facebook.iorg.common.upsell.p017ui.UpsellDontShowAgainCheckbox;
import com.facebook.iorg.common.upsell.server.UpsellDialogScreenContent;
import com.facebook.iorg.common.upsell.server.UpsellPromo;
import com.facebook.iorg.common.upsell.server.ZeroPromoResult;
import com.facebook.iorg.common.upsell.server.ZeroRecommendedPromoResult;
import com.facebook.iorg.common.upsell.server.ZeroSmartUpsellButton;
import com.facebook.iorg.common.upsell.server.ZeroSmartUpsellResult;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.QNr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53552QNr {
    public final C0M4 A02;
    public final /* synthetic */ C51755P0n A03;
    public QZQ A01 = null;
    public View A00 = null;

    public C53552QNr(C0M4 c0m4, C51755P0n c51755P0n) {
        this.A03 = c51755P0n;
        this.A02 = c0m4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0232  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View A00(Context context) {
        C37329Hno c37329Hno;
        String string;
        boolean z;
        String string2;
        String string3;
        int i;
        ZeroSmartUpsellResult zeroSmartUpsellResult;
        int iIntValue;
        View.OnClickListener viewOnClickListenerC54169QxZ;
        String str;
        String str2;
        C0M4 c0m4;
        if (this.A00 == null) {
            if (this.A01 == null && (c0m4 = this.A02) != null) {
                QZQ qzq = (QZQ) c0m4.get();
                this.A01 = qzq;
                C51755P0n c51755P0n = this.A03;
                PromoDataModel promoDataModel = (PromoDataModel) c51755P0n.requireArguments().getParcelable("promo_data_model");
                qzq.A01 = c51755P0n;
                qzq.A00 = promoDataModel;
            }
            QZQ qzq2 = this.A01;
            if (qzq2 != null) {
                if (qzq2 instanceof C51749P0g) {
                    C51749P0g c51749P0g = (C51749P0g) qzq2;
                    c37329Hno = new C37329Hno(context);
                    ZeroRecommendedPromoResult zeroRecommendedPromoResult = ((QZQ) c51749P0g).A01.A02;
                    String str3 = "";
                    String str4 = "";
                    if (zeroRecommendedPromoResult == null) {
                        str2 = "";
                    } else {
                        str2 = zeroRecommendedPromoResult.A02;
                        str3 = zeroRecommendedPromoResult.A0B;
                    }
                    View.OnClickListener viewOnClickListenerC54168QxY = !Platform.stringIsNullOrEmpty(str2) ? new ViewOnClickListenerC54168QxY(c51749P0g, str2, 0) : (!c51749P0g.A03.A06("ussd_upsell") || str3 == null) ? new ViewOnClickListenerC54167QxX(EnumC52191Pew.PROMOS_LIST, c51749P0g, 0) : new ViewOnClickListenerC54168QxY(c51749P0g, str3, 1);
                    Resources resources = context.getResources();
                    SpannableString spannableStringA00 = null;
                    if (zeroRecommendedPromoResult != null) {
                        String str5 = zeroRecommendedPromoResult.A0A;
                        if (!Platform.stringIsNullOrEmpty(str5)) {
                            String str6 = zeroRecommendedPromoResult.A04;
                            if (!Platform.stringIsNullOrEmpty(str6)) {
                                String[] strArrSplit = str5.split(str6);
                                if (strArrSplit.length == 2) {
                                    C22580Anz c22580Anz = new C22580Anz(viewOnClickListenerC54168QxY, c51749P0g, 4);
                                    C0DK c0dk = new C0DK(resources);
                                    c0dk.A03(strArrSplit[0]);
                                    c0dk.A05(c22580Anz, 33);
                                    c0dk.A03(str6);
                                    c0dk.A01();
                                    c0dk.A03(strArrSplit[1]);
                                    spannableStringA00 = c0dk.A00();
                                }
                            }
                        }
                    }
                    boolean zA06 = false;
                    C54175Qxh c54175Qxh = null;
                    String str7 = null;
                    SpannableString spannableString = null;
                    String string4 = null;
                    View.OnClickListener onClickListener = null;
                    String str8 = null;
                    boolean z2 = false;
                    int i2 = ((QZQ) c51749P0g).A01.requireArguments().getInt("title_extra_image_resource_id");
                    String string5 = ((QZQ) c51749P0g).A01.getString(2132021647);
                    ViewOnClickListenerC54169QxZ viewOnClickListenerC54169QxZ2 = new ViewOnClickListenerC54169QxZ(c51749P0g, 5);
                    String string6 = ((QZQ) c51749P0g).A01.getString(2132024489);
                    ViewOnClickListenerC54169QxZ viewOnClickListenerC54169QxZ3 = new ViewOnClickListenerC54169QxZ(c51749P0g, 2);
                    if (spannableStringA00 != null) {
                        spannableString = spannableStringA00;
                        z2 = true;
                    } else {
                        string4 = ((QZQ) c51749P0g).A01.getString(2132035046);
                        onClickListener = viewOnClickListenerC54168QxY;
                    }
                    C40691qE c40691qE = c51749P0g.A00.A00;
                    if (c40691qE.A06("upsell_dont_warn_again")) {
                        c54175Qxh = new C54175Qxh(c51749P0g, 1);
                        zA06 = c40691qE.A06(C18M.A00(59));
                    }
                    if (zeroRecommendedPromoResult != null) {
                        str4 = zeroRecommendedPromoResult.A03;
                        str8 = zeroRecommendedPromoResult.A09;
                        str7 = zeroRecommendedPromoResult.A0A;
                    }
                    C37329Hno.A00(spannableString, viewOnClickListenerC54169QxZ2, viewOnClickListenerC54169QxZ3, onClickListener, c54175Qxh, c37329Hno, null, null, null, null, null, str7, string5, string6, string4, str8, str4, 0, i2, zA06, z2, false);
                } else if (qzq2 instanceof P0W) {
                    P0W p0w = (P0W) qzq2;
                    p0w.A00.A00(QWb.A0F);
                    PromoDataModel promoDataModel2 = ((QZQ) p0w).A00;
                    String str9 = promoDataModel2 != null ? promoDataModel2.A08 : null;
                    C51755P0n c51755P0n2 = p0w.A01;
                    ZeroRecommendedPromoResult zeroRecommendedPromoResult2 = c51755P0n2.A02;
                    String str10 = zeroRecommendedPromoResult2 != null ? zeroRecommendedPromoResult2.A03 : "";
                    String str11 = promoDataModel2.A03;
                    String string7 = c51755P0n2.getString(2132024489);
                    ViewOnClickListenerC54169QxZ viewOnClickListenerC54169QxZ4 = new ViewOnClickListenerC54169QxZ(p0w, 2);
                    C51755P0n c51755P0n3 = p0w.A01;
                    String str12 = ((AbstractC51756P0o) c51755P0n3).A03;
                    String string8 = c51755P0n3.getString(2132024490);
                    if (str12 == "photo_dialtone" || str12 == C18M.A00(400)) {
                        string8 = p0w.A01.getString(2132021647);
                    }
                    ViewOnClickListenerC54169QxZ viewOnClickListenerC54169QxZ5 = new ViewOnClickListenerC54169QxZ(p0w, 3);
                    c37329Hno = new C37329Hno(context);
                    C37329Hno.A01(viewOnClickListenerC54169QxZ5, viewOnClickListenerC54169QxZ4, null, c37329Hno, null, str11, string8, string7, null, str9, str10, false);
                } else if (qzq2 instanceof C51745P0c) {
                    C51745P0c c51745P0c = (C51745P0c) qzq2;
                    c37329Hno = new C37329Hno(context);
                    ZeroRecommendedPromoResult zeroRecommendedPromoResult3 = ((QZQ) c51745P0c).A01.A02;
                    if (zeroRecommendedPromoResult3 != null && (zeroSmartUpsellResult = zeroRecommendedPromoResult3.A00) != null) {
                        String str13 = null;
                        View.OnClickListener onClickListener2 = null;
                        String str14 = null;
                        View.OnClickListener onClickListener3 = null;
                        String str15 = null;
                        View.OnClickListener onClickListener4 = null;
                        String str16 = zeroRecommendedPromoResult3.A03;
                        String str17 = zeroSmartUpsellResult.A03;
                        String str18 = zeroSmartUpsellResult.A01;
                        String str19 = zeroSmartUpsellResult.A02;
                        int i3 = 1;
                        boolean z3 = !zeroSmartUpsellResult.A04;
                        C4GG it = zeroSmartUpsellResult.A00.iterator();
                        while (it.hasNext()) {
                            ZeroSmartUpsellButton zeroSmartUpsellButton = (ZeroSmartUpsellButton) it.next();
                            if (zeroSmartUpsellButton != null && !AbstractC29281Ij.A0A(zeroSmartUpsellButton.A03)) {
                                String str20 = zeroSmartUpsellButton.A03;
                                String str21 = zeroSmartUpsellButton.A00;
                                if (str21 != null) {
                                    for (Integer num : C0RG.A00(5)) {
                                        switch (num.intValue()) {
                                            case 1:
                                                str = "go_to_conf";
                                                break;
                                            case 2:
                                                str = "purchase_api";
                                                break;
                                            case 3:
                                                str = "cancel";
                                                break;
                                            case 4:
                                                str = XplatRemoteAsset.UNKNOWN;
                                                break;
                                            default:
                                                str = "go_to_paid";
                                                break;
                                        }
                                        if (str21.equalsIgnoreCase(str)) {
                                            iIntValue = num.intValue();
                                            if (iIntValue == 0) {
                                                viewOnClickListenerC54169QxZ = new ViewOnClickListenerC54169QxZ(c51745P0c, 3);
                                            } else if (iIntValue == 1) {
                                                viewOnClickListenerC54169QxZ = new ViewOnClickListenerC54167QxX(zeroSmartUpsellButton, c51745P0c, 1);
                                            } else if (iIntValue != 2) {
                                                if (iIntValue == 3) {
                                                    viewOnClickListenerC54169QxZ = new ViewOnClickListenerC54169QxZ(c51745P0c, 2);
                                                }
                                                i3++;
                                            } else {
                                                viewOnClickListenerC54169QxZ = new C51751P0j(zeroSmartUpsellButton, ((QZQ) c51745P0c).A01, c51745P0c, c51745P0c.A01, c51745P0c.A02, c51745P0c.A03);
                                            }
                                            if (i3 == 1) {
                                                str13 = str20;
                                                onClickListener2 = viewOnClickListenerC54169QxZ;
                                            } else if (i3 == 2) {
                                                str14 = str20;
                                                onClickListener3 = viewOnClickListenerC54169QxZ;
                                            } else if (i3 == 3) {
                                                str15 = str20;
                                                onClickListener4 = viewOnClickListenerC54169QxZ;
                                            }
                                            i3++;
                                        }
                                    }
                                    num = C0RG.A0Y;
                                    iIntValue = num.intValue();
                                    if (iIntValue == 0) {
                                    }
                                    if (i3 == 1) {
                                    }
                                    i3++;
                                } else {
                                    num = C0RG.A0Y;
                                    iIntValue = num.intValue();
                                    if (iIntValue == 0) {
                                    }
                                    if (i3 == 1) {
                                    }
                                    i3++;
                                }
                            }
                        }
                        C37329Hno.A01(onClickListener2, onClickListener3, onClickListener4, c37329Hno, str19, str18, str13, str14, str15, str17, str16, z3);
                        c51745P0c.A00 = zeroRecommendedPromoResult3;
                    }
                } else if (qzq2 instanceof C51744P0b) {
                    C51744P0b c51744P0b = (C51744P0b) qzq2;
                    c51744P0b.A00.A01(QWb.A0D, c51744P0b.A02());
                    if (!C18P.A1Y(c51744P0b.A02)) {
                        QZQ.A01(c51744P0b.A01);
                    }
                    ZeroPromoResult zeroPromoResult = ((QZQ) c51744P0b).A01.A01;
                    Preconditions.checkNotNull(zeroPromoResult);
                    UpsellDialogScreenContent upsellDialogScreenContent = (UpsellDialogScreenContent) zeroPromoResult.A02.get(0);
                    ZeroRecommendedPromoResult zeroRecommendedPromoResult4 = ((QZQ) c51744P0b).A01.A02;
                    String str22 = zeroRecommendedPromoResult4 != null ? zeroRecommendedPromoResult4.A03 : "";
                    String str23 = upsellDialogScreenContent.A04;
                    String str24 = upsellDialogScreenContent.A00;
                    String str25 = upsellDialogScreenContent.A01;
                    ViewOnClickListenerC54167QxX viewOnClickListenerC54167QxX = new ViewOnClickListenerC54167QxX(EnumC52191Pew.BORROW_LOAN_CONFIRM, c51744P0b, 0);
                    String str26 = upsellDialogScreenContent.A02;
                    ViewOnClickListenerC54169QxZ viewOnClickListenerC54169QxZ6 = new ViewOnClickListenerC54169QxZ(c51744P0b, 3);
                    String str27 = upsellDialogScreenContent.A03;
                    ViewOnClickListenerC54169QxZ viewOnClickListenerC54169QxZ7 = new ViewOnClickListenerC54169QxZ(c51744P0b, 2);
                    c37329Hno = new C37329Hno(context);
                    C37329Hno.A01(viewOnClickListenerC54167QxX, viewOnClickListenerC54169QxZ6, viewOnClickListenerC54169QxZ7, c37329Hno, null, str24, str25, str26, str27, str23, str22, false);
                } else if (qzq2 instanceof C51748P0f) {
                    C51748P0f c51748P0f = (C51748P0f) qzq2;
                    c51748P0f.A01 = new C37329Hno(context);
                    ZeroRecommendedPromoResult zeroRecommendedPromoResult5 = ((QZQ) c51748P0f).A01.A02;
                    if (zeroRecommendedPromoResult5 != null) {
                        C54175Qxh c54175Qxh2 = null;
                        boolean zA062 = false;
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        C4GG it2 = zeroRecommendedPromoResult5.A01.iterator();
                        while (it2.hasNext()) {
                            UpsellPromo upsellPromo = (UpsellPromo) it2.next();
                            String str28 = upsellPromo.A08;
                            String str29 = upsellPromo.A03;
                            String str30 = upsellPromo.A07;
                            C52642Pqo c52642Pqo = new C52642Pqo();
                            c52642Pqo.A02 = "";
                            c52642Pqo.A04 = str28;
                            c52642Pqo.A01 = str29;
                            c52642Pqo.A03 = str30;
                            c52642Pqo.A00 = upsellPromo;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0t.add(c52642Pqo);
                        }
                        if (!ImmutableList.copyOf((Collection) arrayListA0t).isEmpty()) {
                            String str31 = null;
                            String string9 = null;
                            View.OnClickListener viewOnClickListenerC54169QxZ8 = null;
                            int i4 = ((QZQ) c51748P0f).A01.requireArguments().getInt("title_extra_image_resource_id");
                            String str32 = zeroRecommendedPromoResult5.A03;
                            String str33 = zeroRecommendedPromoResult5.A08;
                            if (AbstractC29281Ij.A0A(str33)) {
                                str33 = zeroRecommendedPromoResult5.A09;
                            }
                            String str34 = zeroRecommendedPromoResult5.A06;
                            String str35 = AbstractC29281Ij.A0A(str34) ? null : str34;
                            if (C18P.A1Y(c51748P0f.A05)) {
                                string9 = ((QZQ) c51748P0f).A01.getString(2132035051);
                                viewOnClickListenerC54169QxZ8 = new ViewOnClickListenerC54167QxX(EnumC52191Pew.USE_DATA_OR_STAY_IN_FREE, c51748P0f, 0);
                            } else {
                                str31 = zeroRecommendedPromoResult5.A0A;
                                if (zeroRecommendedPromoResult5.A0C) {
                                    string9 = ((QZQ) c51748P0f).A01.getString(2132024489);
                                    viewOnClickListenerC54169QxZ8 = new ViewOnClickListenerC54169QxZ(c51748P0f, 2);
                                }
                                C40691qE c40691qE2 = c51748P0f.A02.A00;
                                if (c40691qE2.A06("upsell_dont_warn_again")) {
                                    c54175Qxh2 = new C54175Qxh(c51748P0f, 0);
                                    zA062 = c40691qE2.A06(C18M.A00(59));
                                }
                            }
                            C37329Hno.A00(null, null, viewOnClickListenerC54169QxZ8, null, null, c51748P0f.A01, null, null, null, null, str35, str31, null, string9, null, str33, str32, 0, i4, false, true, false);
                            C51391OsL c51391OsL = new C51391OsL(((QZQ) c51748P0f).A01.getContext());
                            c51391OsL.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                            c51391OsL.setOrientation(1);
                            c51391OsL.setVisibility(8);
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            c51391OsL.A01 = arrayListA0t2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            ViewOnClickListenerC54169QxZ viewOnClickListenerC54169QxZ9 = new ViewOnClickListenerC54169QxZ(c51748P0f, 4);
                            c51391OsL.A00 = viewOnClickListenerC54169QxZ9;
                            Iterator it3 = arrayListA0t2.iterator();
                            while (it3.hasNext()) {
                                ((View) it3.next()).setOnClickListener(viewOnClickListenerC54169QxZ9);
                            }
                            List list = c51391OsL.A01;
                            list.clear();
                            c51391OsL.removeAllViews();
                            C4GG it4 = ImmutableList.copyOf((Collection) arrayListA0t).iterator();
                            P56 p56 = null;
                            while (it4.hasNext()) {
                                C52642Pqo c52642Pqo2 = (C52642Pqo) it4.next();
                                String str36 = c52642Pqo2.A02;
                                if (!AbstractC29281Ij.A0A(str36)) {
                                    Context context2 = c51391OsL.getContext();
                                    TextView textView = new TextView(context2);
                                    textView.setText(str36);
                                    textView.setLayoutParams(new LinearLayout.LayoutParams(-1, C0CS.A00(context2, 48.0f)));
                                    int dimensionPixelSize = c51391OsL.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190014);
                                    textView.setPadding(dimensionPixelSize, 0, dimensionPixelSize, C0CS.A00(context2, 4.0f));
                                    textView.setTypeface(Typeface.DEFAULT_BOLD);
                                    textView.setTextColor(context2.getColor(C01872._name_removed__res_0x7f18027e));
                                    textView.setGravity(80);
                                    c51391OsL.addView(textView);
                                }
                                c51391OsL.addView(C51391OsL.A00(c51391OsL));
                                p56 = new P56(c51391OsL.getContext());
                                View viewInflate = LayoutInflater.from(p56.getContext()).inflate(C01932._name_removed__res_0x7f1e07db, p56);
                                p56.A03 = (TextView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b176a);
                                p56.A01 = (TextView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b02d3);
                                p56.A02 = (TextView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b1335);
                                p56.A00 = (ImageButton) viewInflate.findViewById(R.id._name_removed__res_0x7f0b1329);
                                Resources resources2 = p56.getResources();
                                p56.setPadding(0, resources2.getDimensionPixelSize(R.dimen._name_removed__res_0x7f070066), 0, resources2.getDimensionPixelSize(R.dimen._name_removed__res_0x7f070066));
                                p56.setVisibility(8);
                                String str37 = c52642Pqo2.A04;
                                if (!AbstractC29281Ij.A0A(str37)) {
                                    p56.A03.setText(str37);
                                    p56.A03.setContentDescription(str37);
                                    p56.A03.setVisibility(0);
                                }
                                String str38 = c52642Pqo2.A01;
                                if (!AbstractC29281Ij.A0A(str38)) {
                                    p56.A01.setText(str38);
                                    p56.A01.setContentDescription(str38);
                                    p56.A01.setVisibility(0);
                                }
                                TextView textView2 = p56.A02;
                                Parcelable parcelable = c52642Pqo2.A00;
                                textView2.setTag(parcelable);
                                p56.A00.setTag(parcelable);
                                TextView textView3 = p56.A02;
                                String str39 = c52642Pqo2.A03;
                                textView3.setText(str39);
                                p56.A02.setContentDescription(str39);
                                p56.A02.setVisibility(0);
                                p56.setVisibility(0);
                                View.OnClickListener onClickListener5 = c51391OsL.A00;
                                p56.A02.setOnClickListener(onClickListener5);
                                p56.A00.setOnClickListener(onClickListener5);
                                list.add(p56);
                                c51391OsL.addView(p56);
                            }
                            if (p56 != null) {
                                if (c54175Qxh2 != null) {
                                    Resources resources3 = c51391OsL.getResources();
                                    p56.setPadding(0, resources3.getDimensionPixelSize(R.dimen._name_removed__res_0x7f070066), 0, resources3.getDimensionPixelSize(C01882._name_removed__res_0x7f190004));
                                    UpsellDontShowAgainCheckbox upsellDontShowAgainCheckbox = new UpsellDontShowAgainCheckbox(c51391OsL.getContext());
                                    upsellDontShowAgainCheckbox.A00.setOnCheckedChangeListener(c54175Qxh2);
                                    upsellDontShowAgainCheckbox.A00.setChecked(zA062);
                                    c51391OsL.addView(upsellDontShowAgainCheckbox);
                                }
                                c51391OsL.addView(C51391OsL.A00(c51391OsL));
                            }
                            c51391OsL.setVisibility(0);
                            c51748P0f.A01.A00.addView(c51391OsL);
                            c51748P0f.A00 = zeroRecommendedPromoResult5;
                        }
                    }
                    c37329Hno = c51748P0f.A01;
                } else if (qzq2 instanceof C51747P0e) {
                    C51747P0e c51747P0e = (C51747P0e) qzq2;
                    c51747P0e.A00.A01(QWb.A0C, c51747P0e.A02());
                    c37329Hno = new C37329Hno(context);
                    c37329Hno.A02.setVisibility(0);
                    C40691qE c40691qE3 = c51747P0e.A01;
                    if (c40691qE3.A06(C18M.A00(30)) || c40691qE3.A06("ussd_upsell")) {
                        C51755P0n c51755P0n4 = ((QZQ) c51747P0e).A01;
                        if (c51755P0n4 != null) {
                            C54396R3x.A00(((AbstractC51756P0o) c51755P0n4).A01, c51755P0n4, C0RG.A0C, ((AbstractC51756P0o) c51755P0n4).A03);
                        }
                    } else {
                        ((QZQ) c51747P0e).A01.A1M(EnumC52191Pew.STANDARD_DATA_CHARGES_APPLY);
                    }
                } else if (qzq2 instanceof C51743P0a) {
                    C51743P0a c51743P0a = (C51743P0a) qzq2;
                    c51743P0a.A00.A01(QWb.A09, c51743P0a.A02());
                    if (!C18P.A1Y(c51743P0a.A02)) {
                        QZQ.A01(c51743P0a.A01);
                    }
                    ZeroPromoResult zeroPromoResult2 = ((QZQ) c51743P0a).A01.A01;
                    Preconditions.checkNotNull(zeroPromoResult2);
                    UpsellDialogScreenContent upsellDialogScreenContent2 = (UpsellDialogScreenContent) C18N.A0p(zeroPromoResult2.A02);
                    ZeroRecommendedPromoResult zeroRecommendedPromoResult6 = ((QZQ) c51743P0a).A01.A02;
                    String str40 = zeroRecommendedPromoResult6 != null ? zeroRecommendedPromoResult6.A03 : "";
                    String str41 = upsellDialogScreenContent2.A04;
                    String str42 = upsellDialogScreenContent2.A00;
                    String str43 = upsellDialogScreenContent2.A01;
                    ViewOnClickListenerC54169QxZ viewOnClickListenerC54169QxZ10 = new ViewOnClickListenerC54169QxZ(c51743P0a, 3);
                    c37329Hno = new C37329Hno(context);
                    C37329Hno.A02(viewOnClickListenerC54169QxZ10, c37329Hno, str42, str43, str41, str40);
                } else if (qzq2 instanceof P0Z) {
                    P0Z p0z = (P0Z) qzq2;
                    p0z.A00.A01(QWb.A08, p0z.A02());
                    if (!C18P.A1Y(p0z.A02)) {
                        QZQ.A01(p0z.A01);
                    }
                    UpsellDialogScreenContent upsellDialogScreenContent3 = (UpsellDialogScreenContent) C18N.A0p(((QZQ) p0z).A01.A01.A02);
                    ZeroRecommendedPromoResult zeroRecommendedPromoResult7 = ((QZQ) p0z).A01.A02;
                    String str44 = zeroRecommendedPromoResult7 != null ? zeroRecommendedPromoResult7.A03 : "";
                    String str45 = upsellDialogScreenContent3.A04;
                    String str46 = upsellDialogScreenContent3.A00;
                    String str47 = upsellDialogScreenContent3.A01;
                    ViewOnClickListenerC54169QxZ viewOnClickListenerC54169QxZ11 = new ViewOnClickListenerC54169QxZ(p0z, 2);
                    c37329Hno = new C37329Hno(context);
                    C37329Hno.A02(viewOnClickListenerC54169QxZ11, c37329Hno, str46, str47, str45, str44);
                } else if (qzq2 instanceof P0Y) {
                    P0Y p0y = (P0Y) qzq2;
                    p0y.A00.A01(QWb.A07, p0y.A02());
                    if (!C18P.A1Y(p0y.A02)) {
                        QZQ.A01(p0y.A01);
                    }
                    C51755P0n c51755P0n5 = ((QZQ) p0y).A01;
                    ZeroPromoResult zeroPromoResult3 = c51755P0n5.A01;
                    String str48 = null;
                    ViewOnClickListenerC54169QxZ viewOnClickListenerC54169QxZ12 = null;
                    PromoDataModel promoDataModel3 = ((QZQ) p0y).A00;
                    ZeroRecommendedPromoResult zeroRecommendedPromoResult8 = c51755P0n5.A02;
                    String str49 = zeroRecommendedPromoResult8 != null ? zeroRecommendedPromoResult8.A03 : "";
                    if (zeroPromoResult3 == null) {
                        string = (promoDataModel3 == null || AbstractC29281Ij.A0A(promoDataModel3.A08)) ? ((QZQ) p0y).A01.getString(2132035050) : ((QZQ) p0y).A00.A08;
                        z = true;
                        PromoDataModel promoDataModel4 = ((QZQ) p0y).A00;
                        string2 = (promoDataModel4 == null || AbstractC29281Ij.A0A(promoDataModel4.A03)) ? ((QZQ) p0y).A01.getString(2132035049) : ((QZQ) p0y).A00.A03;
                        PromoDataModel promoDataModel5 = ((QZQ) p0y).A00;
                        string3 = (promoDataModel5 == null || AbstractC29281Ij.A0A(promoDataModel5.A02)) ? ((QZQ) p0y).A01.getString(2132035047) : ((QZQ) p0y).A00.A02;
                        i = 2;
                    } else {
                        UpsellDialogScreenContent upsellDialogScreenContent4 = (UpsellDialogScreenContent) C18N.A0p(zeroPromoResult3.A02);
                        string = upsellDialogScreenContent4.A04;
                        z = false;
                        string2 = upsellDialogScreenContent4.A00;
                        str48 = upsellDialogScreenContent4.A01;
                        viewOnClickListenerC54169QxZ12 = new ViewOnClickListenerC54169QxZ(p0y, 2);
                        string3 = upsellDialogScreenContent4.A02;
                        i = 3;
                    }
                    ViewOnClickListenerC54169QxZ viewOnClickListenerC54169QxZ13 = new ViewOnClickListenerC54169QxZ(p0y, i);
                    c37329Hno = new C37329Hno(context);
                    C37329Hno.A00(null, viewOnClickListenerC54169QxZ12, viewOnClickListenerC54169QxZ13, null, null, c37329Hno, null, null, null, null, null, string2, str48, string3, null, string, str49, 0, 0, false, false, z);
                } else if (qzq2 instanceof P0X) {
                    P0X p0x = (P0X) qzq2;
                    p0x.A00.A01(QWb.A06, p0x.A02());
                    c37329Hno = new C37329Hno(context);
                    p0x.A03(c37329Hno);
                } else {
                    C51746P0d c51746P0d = (C51746P0d) qzq2;
                    QP1 qp1 = c51746P0d.A00;
                    if (qp1 != null) {
                        qp1.A01(QWb.A04, c51746P0d.A02());
                    }
                    if (!C18P.A1Y(c51746P0d.A04)) {
                        QZQ.A01(c51746P0d.A02);
                    }
                    UpsellDialogScreenContent upsellDialogScreenContent5 = (UpsellDialogScreenContent) ((QZQ) c51746P0d).A01.A01.A02.get(1);
                    C51755P0n c51755P0n6 = ((QZQ) c51746P0d).A01;
                    ZeroRecommendedPromoResult zeroRecommendedPromoResult9 = c51755P0n6.A02;
                    String str50 = zeroRecommendedPromoResult9 != null ? zeroRecommendedPromoResult9.A03 : "";
                    String str51 = upsellDialogScreenContent5.A04;
                    String str52 = upsellDialogScreenContent5.A00;
                    String str53 = upsellDialogScreenContent5.A01;
                    C51750P0h c51750P0h = new C51750P0h(c51755P0n6, c51746P0d, qp1, c51746P0d.A01, c51746P0d.A03);
                    String str54 = upsellDialogScreenContent5.A02;
                    ViewOnClickListenerC54169QxZ viewOnClickListenerC54169QxZ14 = new ViewOnClickListenerC54169QxZ(c51746P0d, 2);
                    c37329Hno = new C37329Hno(context);
                    C37329Hno.A01(c51750P0h, viewOnClickListenerC54169QxZ14, null, c37329Hno, null, str52, str53, str54, null, str51, str50, false);
                }
                this.A00 = c37329Hno;
            }
        }
        return this.A00;
    }
}
