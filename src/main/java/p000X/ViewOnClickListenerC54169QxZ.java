package p000X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.iorg.common.upsell.model.PromoDataModel;
import com.facebook.iorg.common.upsell.server.UpsellPromo;
import com.facebook.iorg.common.upsell.server.ZeroRecommendedPromoResult;
import com.facebook.messaging.location.model.NearbyPlace;
import com.facebook.messaging.location.picker.NearbyPlacesView;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import com.facebook.orca.R;
import com.facebook.smartcapture.docauth.CaptureState;
import com.facebook.smartcapture.logging.IdCaptureButton;
import com.facebook.smartcapture.view.IdCaptureActivity;
import com.facebook.smartcapture.view.IdCaptureBaseActivity;
import com.facebook.smartcapture.view.PhotoReviewActivity;
import com.facebook.smartcapture.view.SelfieCaptureActivity;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.crypto.NoSuchPaddingException;
import redex.C$StoreFenceHelper;

/* renamed from: X.QxZ */
/* loaded from: classes10.dex */
public final class ViewOnClickListenerC54169QxZ implements View.OnClickListener {

    /* renamed from: $t */
    public final int f3145$t;
    public final Object A00;

    public ViewOnClickListenerC54169QxZ(Object obj, int i) {
        this.f3145$t = i;
        this.A00 = obj;
    }

    public static void A00(View view, Object obj, int i) {
        view.setOnClickListener(new ViewOnClickListenerC54169QxZ(obj, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:264:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x02db  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) throws IllegalAccessException, InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IllegalArgumentException, InvocationTargetException {
        int iA05;
        int i;
        int i2;
        Bundle bundleA0O;
        int i3;
        InterfaceC44339Kv0 interfaceC44339Kv0;
        InterfaceC55915RsI interfaceC55915RsIA00;
        switch (this.f3145$t) {
            case 0:
                iA05 = C0DX.A05(467673540);
                ((AbstractC51756P0o) this.A00).A1K();
                i = -457380522;
                break;
            case 1:
                iA05 = C0DX.A05(-571442775);
                ((AbstractC51756P0o) this.A00).A1K();
                i = 1280127491;
                break;
            case 2:
                iA05 = C0DX.A05(1352895203);
                ((QZQ) this.A00).A01.A1K();
                i = -153048714;
                break;
            case 3:
                iA05 = C0DX.A05(1566879149);
                ((QZQ) this.A00).A01.A1L();
                i = 2035810906;
                break;
            case 4:
                iA05 = C0DX.A05(-563382540);
                UpsellPromo upsellPromo = (UpsellPromo) view.getTag();
                if (!upsellPromo.A09) {
                    String str = upsellPromo.A00;
                    boolean zA0A = AbstractC29281Ij.A0A(str);
                    C51748P0f c51748P0f = (C51748P0f) this.A00;
                    if (!zA0A) {
                        c51748P0f.A04.A00(QWb.A0A);
                        new C14530dk().Bd4(((QZQ) c51748P0f).A01.getContext(), C0C4.A04(str));
                        i = 1204545724;
                        break;
                    } else {
                        Resources resources = ((QZQ) c51748P0f).A01.requireContext().getResources();
                        PromoDataModel promoDataModel = new PromoDataModel();
                        promoDataModel.A05 = upsellPromo.A01;
                        String str2 = upsellPromo.A02;
                        promoDataModel.A09 = str2;
                        promoDataModel.A06 = upsellPromo.A03;
                        promoDataModel.A02 = resources.getString(2132035048);
                        promoDataModel.A04 = upsellPromo.A04;
                        promoDataModel.A01 = C0RG.A01;
                        ZeroRecommendedPromoResult zeroRecommendedPromoResult = c51748P0f.A00;
                        if (zeroRecommendedPromoResult == null || AbstractC29281Ij.A0A(zeroRecommendedPromoResult.A05) || AbstractC29281Ij.A0A(str2)) {
                            promoDataModel.A08 = resources.getString(2132035053);
                            promoDataModel.A07 = upsellPromo.A06;
                        } else {
                            promoDataModel.A08 = c51748P0f.A00.A05;
                            promoDataModel.A03 = str2;
                        }
                        ((QZQ) c51748P0f).A01.requireArguments().putParcelable("promo_data_model", promoDataModel);
                        ((QZQ) c51748P0f).A01.A1M(EnumC52191Pew.BUY_CONFIRM);
                        i = 262683558;
                        break;
                    }
                } else {
                    C51748P0f c51748P0f2 = (C51748P0f) this.A00;
                    c51748P0f2.A04.A00(QWb.A0B);
                    if (c51748P0f2.A03) {
                        c51748P0f2.A02.A00(((AbstractC51756P0o) ((QZQ) c51748P0f2).A01).A03);
                    }
                    ((QZQ) c51748P0f2).A01.A1L();
                    i = -1815783907;
                    break;
                }
                break;
            case 5:
                iA05 = C0DX.A05(544524279);
                C51749P0g c51749P0g = (C51749P0g) this.A00;
                InterfaceC15950gF interfaceC15950gF = C51749P0g.A04;
                if (c51749P0g.A01) {
                    c51749P0g.A00.A00(((AbstractC51756P0o) ((QZQ) c51749P0g).A01).A03);
                }
                ((QZQ) c51749P0g).A01.A1L();
                i = -1820900996;
                break;
            case 6:
                iA05 = C0DX.A05(547849618);
                ReqContext reqContextA04 = C03H.A04("NearbyPlacesView", ReqContextTypeResolver.resolveName(AnonymousClass000.A00(82)));
                try {
                    NearbyPlacesView nearbyPlacesView = (NearbyPlacesView) this.A00;
                    int iA04 = RecyclerView.A04(view);
                    QHZ qhz = nearbyPlacesView.A05;
                    if (qhz != null) {
                        C37506Hs1 c37506Hs1 = nearbyPlacesView.A04;
                        Preconditions.checkNotNull(c37506Hs1.A03);
                        ImmutableList immutableList = c37506Hs1.A03;
                        AbstractC51642Owp abstractC51642Owp = qhz.A01;
                        if (AbstractC50867Og2.A19(abstractC51642Owp)) {
                            AbstractC51642Owp.A02((NearbyPlace) immutableList.get(iA04), abstractC51642Owp);
                        }
                    }
                    InterfaceC55677Rme interfaceC55677Rme = nearbyPlacesView.A03;
                    if (interfaceC55677Rme != null) {
                        C37506Hs1 c37506Hs12 = nearbyPlacesView.A04;
                        Preconditions.checkNotNull(c37506Hs12.A03);
                        interfaceC55677Rme.CGt((NearbyPlace) c37506Hs12.A03.get(iA04));
                    }
                    if (reqContextA04 != null) {
                        reqContextA04.close();
                    }
                    i = -282758038;
                    break;
                } catch (Throwable th) {
                    if (reqContextA04 != null) {
                        try {
                            reqContextA04.close();
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        }
                    }
                    C0DX.A0B(459623068, iA05);
                    throw th;
                }
            case 7:
                iA05 = C0DX.A05(1471195169);
                NearbyPlacesView nearbyPlacesView2 = (NearbyPlacesView) this.A00;
                View view2 = (View) view.getParent();
                if (view2 != null) {
                    int iA042 = RecyclerView.A04(view2);
                    C37506Hs1 c37506Hs13 = nearbyPlacesView2.A04;
                    Preconditions.checkNotNull(c37506Hs13.A03);
                    NearbyPlace nearbyPlace = (NearbyPlace) c37506Hs13.A03.get(iA042);
                    InterfaceC55677Rme interfaceC55677Rme2 = nearbyPlacesView2.A02;
                    if (interfaceC55677Rme2 != null && !nearbyPlace.A0C) {
                        interfaceC55677Rme2.CGt(nearbyPlace);
                    }
                }
                i = 658147374;
                break;
            case 8:
                iA05 = C0DX.A05(1038025998);
                C51549OvF c51549OvF = (C51549OvF) this.A00;
                List list = C44C.A0J;
                C9HX c9hx = c51549OvF.A04;
                if (c9hx != null) {
                    c51549OvF.A05.invoke(c9hx);
                }
                i = 242163571;
                break;
            case 9:
                iA05 = C0DX.A05(263946824);
                C51641Owo c51641Owo = ((MsgrQuicksnapComposerFragment) this.A00).A05;
                if (c51641Owo != null) {
                    C52836PuF c52836PuF = c51641Owo.A00;
                    if (c52836PuF != null) {
                        c52836PuF.A01();
                    }
                    c51641Owo.A04 = !c51641Owo.A04;
                }
                i = -443526542;
                break;
            case 10:
                iA05 = C0DX.A05(1358981584);
                AbstractC52687Prf abstractC52687Prf = (AbstractC52687Prf) this.A00;
                C52875Puv c52875Puv = null;
                C54076Qnv c54076Qnv = abstractC52687Prf.A04;
                C06E c06e = c54076Qnv.A0G;
                AbstractC53780Qb1 abstractC53780Qb1 = c06e.isEmpty() ? c54076Qnv.A06 : ((C54193Qy1) c06e.A0R()).A01;
                if (abstractC53780Qb1 == null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("No current destination found. Ensure a navigation graph has been set for NavController ");
                    sbA0k.append(abstractC52687Prf);
                    sbA0k.append('.');
                    throw AbstractC50864Ofz.A0q(sbA0k);
                }
                C53593QQi c53593QQiA01 = abstractC53780Qb1.A01();
                if (c53593QQiA01 != null) {
                    c52875Puv = c53593QQiA01.A02;
                    i2 = c53593QQiA01.A00;
                    Bundle bundle = c53593QQiA01.A01;
                    if (bundle != null) {
                        bundleA0O = AbstractC50865Og0.A0O(0);
                        bundleA0O.putAll(bundle);
                    }
                    if (i2 == 0) {
                        AbstractC53780Qb1 abstractC53780Qb1A0B = abstractC52687Prf.A04.A0B(null, i2);
                        if (abstractC53780Qb1A0B == null) {
                            C52360Ply c52360Ply = abstractC52687Prf.A03;
                            String strA00 = AbstractC52907PvV.A00(c52360Ply, i2);
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            if (c53593QQiA01 == null) {
                                sbA0k2.append("Navigation action/destination ");
                                sbA0k2.append(strA00);
                                throw AnonymousClass002.A05(abstractC53780Qb1, " cannot be found from the current destination ", sbA0k2);
                            }
                            sbA0k2.append("Navigation destination ");
                            sbA0k2.append(strA00);
                            sbA0k2.append(" referenced from action ");
                            sbA0k2.append(AbstractC52907PvV.A00(c52360Ply, R.id._name_removed__res_0x7f0b0895));
                            throw AnonymousClass002.A05(abstractC53780Qb1, " cannot be found from the current destination ", sbA0k2);
                        }
                        abstractC52687Prf.A04.A0C(bundleA0O, abstractC53780Qb1A0B, c52875Puv);
                    } else {
                        if (c52875Puv == null || (i3 = c52875Puv.A04) == -1) {
                            throw AnonymousClass001.A0L("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo");
                        }
                        boolean z = c52875Puv.A05;
                        C54076Qnv c54076Qnv2 = abstractC52687Prf.A04;
                        if (c54076Qnv2.A0E(i3, z, false)) {
                            C54076Qnv.A07(c54076Qnv2);
                        }
                    }
                    i = -1604717887;
                    break;
                } else {
                    i2 = R.id._name_removed__res_0x7f0b0895;
                }
                bundleA0O = null;
                if (i2 == 0) {
                }
                i = -1604717887;
                break;
            case 11:
                iA05 = C0DX.A05(473630102);
                WeakReference weakReference = ((P4d) this.A00).A00;
                if (weakReference != null && (interfaceC44339Kv0 = (InterfaceC44339Kv0) weakReference.get()) != null) {
                    R8C r8c = ((IdCaptureActivity) interfaceC44339Kv0).A03;
                    if (r8c == null) {
                        AbstractC165607oQ.A1C();
                        throw C0RU.createAndThrow();
                    }
                    r8c.A08.A02();
                    r8c.A04 = CaptureState.DOWNLOADING_DEPS;
                    R8C.A02(null, r8c, false);
                    r8c.A0A.logButtonClick(IdCaptureButton.DOWNLOAD_RETRY);
                }
                i = -1621561001;
                break;
            case 12:
                iA05 = C0DX.A05(1776772819);
                ((Fragment) this.A00).requireActivity().onBackPressed();
                i = 53396786;
                break;
            case 13:
                iA05 = C0DX.A05(1687143280);
                P4f p4f = (P4f) this.A00;
                p4f.A04 = 1.0f;
                ImageView imageView = p4f.A0G;
                C24750yX.A0F(imageView);
                imageView.setScaleX(1.0f);
                ImageView imageView2 = p4f.A0G;
                C24750yX.A0F(imageView2);
                imageView2.setScaleY(1.0f);
                ImageView imageView3 = p4f.A0G;
                C24750yX.A0F(imageView3);
                imageView3.setTranslationX(0.0f);
                ImageView imageView4 = p4f.A0G;
                C24750yX.A0F(imageView4);
                imageView4.setTranslationY(0.0f);
                WeakReference weakReference2 = ((AbstractC51818P4g) p4f).A00;
                C24750yX.A0F(weakReference2);
                Object obj = (InterfaceC55541RkA) weakReference2.get();
                if (obj != null) {
                    ((IdCaptureBaseActivity) obj).A2f().logButtonClick(IdCaptureButton.EXPAND_FULL_PHOTO);
                }
                p4f.A0Z = true;
                ViewGroup viewGroup = p4f.A09;
                C24750yX.A0F(viewGroup);
                viewGroup.removeView(p4f.A0B);
                Context contextRequireContext = p4f.requireContext();
                FrameLayout frameLayout = p4f.A0B;
                C24750yX.A0F(frameLayout);
                p4f.A0U = new C37302Hmr(contextRequireContext, frameLayout, 0, true);
                ViewGroup viewGroup2 = p4f.A09;
                C24750yX.A0F(viewGroup2);
                viewGroup2.addView(p4f.A0U);
                C37302Hmr c37302Hmr = p4f.A0U;
                C24750yX.A0F(c37302Hmr);
                c37302Hmr.A01();
                i = 1670766565;
                break;
            case 14:
                iA05 = C0DX.A05(425999602);
                P4f p4f2 = (P4f) this.A00;
                C37302Hmr c37302Hmr2 = p4f2.A0U;
                if (c37302Hmr2 != null) {
                    c37302Hmr2.A00();
                    p4f2.A0U = null;
                }
                p4f2.A0Z = false;
                i = 1247126845;
                break;
            case 15:
                iA05 = C0DX.A05(227202350);
                WeakReference weakReference3 = ((AbstractC51818P4g) this.A00).A00;
                C24750yX.A0F(weakReference3);
                InterfaceC55541RkA interfaceC55541RkA = (InterfaceC55541RkA) weakReference3.get();
                if (interfaceC55541RkA != null) {
                    PhotoReviewActivity photoReviewActivity = (PhotoReviewActivity) interfaceC55541RkA;
                    Intent intent = new Intent();
                    String str3 = photoReviewActivity.A01;
                    if (str3 != null) {
                        intent.setData(AbstractC50864Ofz.A0S(str3));
                    }
                    photoReviewActivity.setResult(-1, intent);
                    photoReviewActivity.finish();
                }
                i = -1284266191;
                break;
            case 16:
                iA05 = C0DX.A05(100045982);
                WeakReference weakReference4 = ((AbstractC51818P4g) this.A00).A00;
                C24750yX.A0F(weakReference4);
                Object obj2 = (InterfaceC55541RkA) weakReference4.get();
                if (obj2 != null) {
                    IdCaptureBaseActivity idCaptureBaseActivity = (IdCaptureBaseActivity) obj2;
                    idCaptureBaseActivity.setResult(0);
                    idCaptureBaseActivity.finish();
                    idCaptureBaseActivity.A2f().logButtonClick(IdCaptureButton.RETAKE_PHOTO);
                }
                i = -123008014;
                break;
            case 17:
                iA05 = C0DX.A05(-355347608);
                R2L r2l = (R2L) ((Reference) this.A00).get();
                if (r2l != null && (interfaceC55915RsIA00 = R2L.A00(r2l)) != null) {
                    r2l.A0S = true;
                    List listUnmodifiableList = Collections.unmodifiableList(r2l.A0A.A03);
                    C24750yX.A0C(listUnmodifiableList);
                    SelfieCaptureActivity selfieCaptureActivity = (SelfieCaptureActivity) interfaceC55915RsIA00;
                    C51407Osf c51407Osf = selfieCaptureActivity.A01;
                    C24750yX.A0F(c51407Osf);
                    View view3 = c51407Osf.mView;
                    int width = view3 == null ? 0 : view3.getWidth();
                    C51407Osf c51407Osf2 = selfieCaptureActivity.A01;
                    C24750yX.A0F(c51407Osf2);
                    View view4 = c51407Osf2.mView;
                    int height = view4 == null ? 0 : view4.getHeight();
                    int i4 = r2l.A05;
                    int i5 = r2l.A04;
                    C52668PrL c52668PrL = new C52668PrL();
                    c52668PrL.A05 = listUnmodifiableList;
                    c52668PrL.A03 = width;
                    c52668PrL.A02 = height;
                    c52668PrL.A01 = i4;
                    c52668PrL.A00 = i5;
                    c52668PrL.A04 = r2l;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    QX5 qx5 = new QX5(c52668PrL);
                    qx5.A00 = 500.0f;
                    qx5.A01 = 500.0f;
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(1000L);
                    List<Animator> list2 = qx5.A04;
                    list2.add(valueAnimatorOfFloat);
                    QX5.A00(qx5, -500.0f, -500.0f, 0.0f, 0.0f);
                    Iterator it = c52668PrL.A05.iterator();
                    while (it.hasNext()) {
                        int iOrdinal = ((EnumC39886IwV) it.next()).ordinal();
                        if (iOrdinal == 0) {
                            QX5.A00(qx5, 0.0f, 0.0f, 0.0f, -0.15f);
                            QX5.A00(qx5, 0.0f, 0.0f, 0.0f, 0.15f);
                        } else if (iOrdinal == 2) {
                            QX5.A00(qx5, 0.0f, 0.0f, 0.0f, 0.15f);
                            QX5.A00(qx5, 0.0f, 0.0f, 0.0f, -0.15f);
                        } else if (iOrdinal == 1) {
                            QX5.A00(qx5, 0.0f, 0.0f, 0.15f, 0.0f);
                            QX5.A00(qx5, 0.0f, 0.0f, -0.15f, 0.0f);
                        } else {
                            if (iOrdinal != 3) {
                                throw C18N.A16();
                            }
                            QX5.A00(qx5, 0.0f, 0.0f, -0.15f, 0.0f);
                            QX5.A00(qx5, 0.0f, 0.0f, 0.15f, 0.0f);
                        }
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playSequentially(list2);
                    C0ID.A00(animatorSet);
                }
                i = 163200191;
                break;
            case 18:
                iA05 = C0DX.A05(1728633757);
                ((AbstractC51756P0o) this.A00).A1K();
                i = 1115818274;
                break;
            case 19:
                iA05 = C0DX.A05(645650244);
                C51754P0m c51754P0m = (C51754P0m) this.A00;
                if (c51754P0m.A01) {
                    c51754P0m.A00.A00(c51754P0m.A03);
                }
                c51754P0m.A1L();
                i = -1288728400;
                break;
            default:
                iA05 = C0DX.A05(115318974);
                ((AbstractC51756P0o) this.A00).A1K();
                i = 809122026;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
