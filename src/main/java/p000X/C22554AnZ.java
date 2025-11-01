package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.locationsharing.core.models.MultiLocationDirectionViewModel;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.data.repository.user.UserDataModel;
import com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment;
import com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragmentContainer;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.internalprefs.presence.C0147x2c7d673;
import com.facebook.messaging.internalprefs.presence.StatusInjectDialogFragment;
import com.facebook.messaging.livelocation.staticmultilocationmap.LocationMultiLocationMapCardDialogFragment;
import com.facebook.messaging.marketplace.banner.plugins.moreoptionscta.MarketplaceMoreOptionsCtaHandler;
import com.facebook.messaging.media.download.params.response.DownloadedMedia;
import com.facebook.messaging.media.mediapicker.standalone.composer.event.StandaloneMediaPickerStateChangeEvent;
import com.facebook.messaging.media.mediapicker.standalone.composer.event.UnselectMediaItemEvent;
import com.facebook.messaging.media.mediapicker.standalone.composer.fragment.StandaloneMediaPickerFragment;
import com.facebook.messaging.media.mediapicker.standalone.composer.renderer.StandaloneMediaPickerComposerRenderer;
import com.facebook.messaging.media.plugins.mediapicker.composerkeyboard.MediaPickerComposerKeyboardFactoryImplementation;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.media.viewer.gridview.MediaGridViewFragment;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.presence.api.model.Note;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.composer.externalmedia.events.LaunchExternalMediaPickerEvent;
import com.facebook.xapp.messaging.composer.softinput.event.RequestHideSoftInput;
import com.facebook.xapp.messaging.composer.sticker.event.AfterSoftInputClosedEvent;
import com.facebook.xapp.messaging.threadview.model.imagine.ImagineMetadata;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.C$StoreFenceHelper;

/* renamed from: X.AnZ */
/* loaded from: classes6.dex */
public final class C22554AnZ extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f964$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22554AnZ(Object obj, int i) {
        super(1);
        this.f964$t = i;
        this.A00 = obj;
    }

    private final void A00() {
        C25131Bqy c25131Bqy = (C25131Bqy) this.A00;
        AbstractC22352AkD.A1J(c25131Bqy.A06.A00, new C26599CgO());
        C137236bs c137236bs = c25131Bqy.A05;
        AbstractC167517se.A02(c137236bs, new C74n(null, null, null, null, AnonymousClass001.A0x(), AwakeTimeSinceBootClock.INSTANCE.nowNanos()));
        Iterator it = c25131Bqy.A03.A01.iterator();
        while (it.hasNext()) {
            Uri uri = ((MediaResource) it.next()).A0G;
            C24750yX.A0G(uri, 1);
            UnselectMediaItemEvent unselectMediaItemEvent = new UnselectMediaItemEvent();
            unselectMediaItemEvent.A00 = uri;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC167517se.A02(c137236bs, unselectMediaItemEvent);
        }
        c25131Bqy.A0A.A04();
        StandaloneMediaPickerStateChangeEvent standaloneMediaPickerStateChangeEvent = new StandaloneMediaPickerStateChangeEvent();
        standaloneMediaPickerStateChangeEvent.A00 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, standaloneMediaPickerStateChangeEvent);
        AbstractC167517se.A02(c137236bs, RequestHideSoftInput.A03);
        AbstractC167517se.A02(c137236bs, AfterSoftInputClosedEvent.A03);
        InterfaceC30041E6e interfaceC30041E6e = c25131Bqy.A02;
        if (interfaceC30041E6e != null) {
            ExpandableBottomSheetDialogFragmentContainer expandableBottomSheetDialogFragmentContainer = ((ExpandableBottomSheetDialogFragment) ((C28147DNx) interfaceC30041E6e).A00).A00;
            if (expandableBottomSheetDialogFragmentContainer == null) {
                C24750yX.A0O("container");
                throw C0RU.createAndThrow();
            }
            if (expandableBottomSheetDialogFragmentContainer.getLayoutParams().height == expandableBottomSheetDialogFragmentContainer.A01 - expandableBottomSheetDialogFragmentContainer.A03) {
                expandableBottomSheetDialogFragmentContainer.A07 = true;
                ExpandableBottomSheetDialogFragmentContainer.A00(expandableBottomSheetDialogFragmentContainer, expandableBottomSheetDialogFragmentContainer.A02);
            }
        }
    }

    private final void A01(Intent intent) {
        AbstractC22357AkI.A1P(intent);
        LaunchExternalMediaPickerEvent launchExternalMediaPickerEvent = new LaunchExternalMediaPickerEvent();
        launchExternalMediaPickerEvent.A00 = intent;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(((C24835BmC) this.A00).A05, launchExternalMediaPickerEvent);
    }

    private final void A02(C1OX c1ox) {
        C24750yX.A0G(c1ox, 0);
        C28407DZs c28407DZs = new C28407DZs();
        c28407DZs.A00 = new C39621o7(AbstractC22358AkJ.A0H());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1ox.A00(c28407DZs, E01.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:373:0x0364, code lost:
    
        if (r6 == null) goto L374;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0391  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        InterfaceC165107nL interfaceC165107nL;
        C112665Pu c112665PuA0M;
        GestureDetector gestureDetector;
        boolean zOnTouchEvent;
        HT4 ht4A0J;
        Window window;
        String str;
        C40899JXc c40899JXc;
        Object next;
        Map map;
        int i;
        Context contextRequireContext;
        String str2;
        String strA0c;
        Object next2;
        switch (this.f964$t) {
            case 0:
                User user = ((UserDataModel) obj).A00;
                if (user != null) {
                    ((FeedbackReportFragment) this.A00).A1d(user, false);
                }
                return C0Es.A00;
            case 1:
                C24750yX.A0G(obj, 0);
                AbstractC22352AkD.A1U(this.A00, obj);
                return C0Es.A00;
            case 2:
                C27281Cru c27281Cru = ((C25047Bpc) this.A00).A01;
                Note note = c27281Cru.A03;
                if (note != null) {
                    AbstractC42681u7.A02(null, new C0147x2c7d673(CoroutineExceptionHandler.Key), new C22458Aly(c27281Cru.A00, note, null, 46), LifecycleOwnerKt.getLifecycleScope(c27281Cru.A02), 2);
                }
                return C0Es.A00;
            case 3:
                B4K b4k = ((C25047Bpc) this.A00).A01.A02;
                C0X0 c0x0A09 = AbstractC22352AkD.A09(b4k);
                User user2 = (User) b4k.A05.getValue();
                Bundle bundleA0C = AbstractC22356AkH.A0C(user2, 1);
                bundleA0C.putParcelable("user", user2);
                StatusInjectDialogFragment statusInjectDialogFragment = new StatusInjectDialogFragment();
                statusInjectDialogFragment.setArguments(bundleA0C);
                statusInjectDialogFragment.A0x(c0x0A09, "StatusInjectDialogFragment");
                return C0Es.A00;
            case 4:
                ((StatusInjectDialogFragment) this.A00).A03 = AbstractC93744aC.A0r(AbstractC22355AkG.A0P(obj).A00());
                return C0Es.A00;
            case 5:
                ((StatusInjectDialogFragment) this.A00).A02 = AbstractC93744aC.A0r(AbstractC22355AkG.A0P(obj).A00());
                return C0Es.A00;
            case 6:
                C27484Cvt c27484CvtA0P = AbstractC22355AkG.A0P(obj);
                if (!AbstractC93744aC.A0r(c27484CvtA0P.A00()).equals("")) {
                    if (AbstractC22352AkD.A0y("\\d*").A08(AbstractC93744aC.A0r(c27484CvtA0P.A00()))) {
                        ((StatusInjectDialogFragment) this.A00).A01 = C18O.A0c(AbstractC93744aC.A0r(c27484CvtA0P.A00()));
                    }
                }
                return C0Es.A00;
            case 7:
                HT4 ht4 = (HT4) ((AbstractC1519679d) obj).A03;
                return String.valueOf((ht4 == null || (ht4A0J = C18N.A0J(ht4, C23618BFf.class, -57227675, 949988408)) == null) ? null : ht4A0J.A0t(-1503905936));
            case 8:
                List list = (List) obj;
                InterfaceC30073E7k interfaceC30073E7k = (InterfaceC30073E7k) this.A00;
                C24750yX.A0F(list);
                zOnTouchEvent = interfaceC30073E7k.CVg(list);
                return Boolean.valueOf(zOnTouchEvent);
            case 9:
                C24750yX.A0G(obj, 0);
                ((InterfaceC36417HRx) this.A00).onSuccess(obj);
                return C0Es.A00;
            case 10:
            case 11:
                Throwable th = (Throwable) obj;
                C24750yX.A0G(th, 0);
                ((HRT) this.A00).onError(th);
                return C0Es.A00;
            case 12:
                C24750yX.A0G(obj, 0);
                AbstractC22352AkD.A1V(this.A00, obj);
                return C0Es.A00;
            case 13:
                MultiLocationDirectionViewModel multiLocationDirectionViewModel = (MultiLocationDirectionViewModel) obj;
                C24750yX.A0G(multiLocationDirectionViewModel, 0);
                LocationMultiLocationMapCardDialogFragment locationMultiLocationMapCardDialogFragment = (LocationMultiLocationMapCardDialogFragment) this.A00;
                if (locationMultiLocationMapCardDialogFragment.A01 != null) {
                    GPg.A01(locationMultiLocationMapCardDialogFragment.getContext(), (GPg) C273418w.A0D(locationMultiLocationMapCardDialogFragment.A07), multiLocationDirectionViewModel.A03, null, multiLocationDirectionViewModel.A00, multiLocationDirectionViewModel.A01);
                    return C0Es.A00;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 14:
                ((C41996JtR) AbstractC272018e.A05(115537)).A06((Context) this.A00, null, new C23927BRe(AbstractC22356AkH.A0v(obj), null, null), E00.A00);
                return C0Es.A00;
            case 15:
                C141626jv c141626jvA02 = AbstractC41826JoJ.A02(((C41611JkR) this.A00).A02, false);
                c141626jvA02.A04(EnumC40018Iyh.A09, "8");
                c141626jvA02.A04(EnumC40018Iyh.A05, "deterministic_entrypoint");
                c141626jvA02.A03();
                return C0Es.A00;
            case 16:
                B53.A03((B53) this.A00);
                return C0Es.A00;
            case 17:
                C27325Csh c27325Csh = (C27325Csh) ((BTR) this.A00).A00;
                MarketplaceMoreOptionsCtaHandler marketplaceMoreOptionsCtaHandler = c27325Csh.A03;
                ImmutableList immutableListA00 = ((C30301Nb) C273418w.A0D(marketplaceMoreOptionsCtaHandler.A06)).A00(marketplaceMoreOptionsCtaHandler.A01);
                BSl bSl = c27325Csh.A02;
                String str3 = bSl.A02;
                if (immutableListA00.contains(str3)) {
                    C24750yX.A0F(((C140226hG) C273418w.A0D(marketplaceMoreOptionsCtaHandler.A03)).A00(DTW.A00, bSl.A00));
                } else {
                    marketplaceMoreOptionsCtaHandler.A0B.A02(c27325Csh.A00, c27325Csh.A01, c27325Csh.A04, c27325Csh.A05, Long.valueOf(bSl.A00), str3, null);
                }
                JB9 jb9 = marketplaceMoreOptionsCtaHandler.A02;
                if (jb9 != null) {
                    jb9.A01();
                }
                return C0Es.A00;
            case 18:
                A02((C1OX) obj);
                return C0Es.A00;
            case 19:
                c112665PuA0M = AbstractC22355AkG.A0M(obj);
                gestureDetector = (GestureDetector) this.A00;
                zOnTouchEvent = gestureDetector.onTouchEvent(c112665PuA0M.A00());
                return Boolean.valueOf(zOnTouchEvent);
            case 20:
                zOnTouchEvent = false;
                C24750yX.A0G(obj, 0);
                return Boolean.valueOf(zOnTouchEvent);
            case 21:
                A00();
                return C0Es.A00;
            case 22:
                A01((Intent) obj);
                return C0Es.A00;
            case 23:
                C149636y2 c149636y2 = (C149636y2) obj;
                DXI dxi = (DXI) this.A00;
                InterfaceC12750aj interfaceC12750aj = dxi.A0u;
                interfaceC165107nL = interfaceC12750aj;
                if (interfaceC12750aj != 0) {
                    c149636y2.A0B = interfaceC12750aj;
                    c149636y2.A03(dxi.A0S);
                    c149636y2.A02(dxi.A0n);
                    c149636y2.A01(dxi.A02);
                    c149636y2.A04 = dxi.A0Q;
                    c149636y2.A02 = DXI.A0A(dxi);
                    c149636y2.A09 = dxi.A0Y;
                    Context context = dxi.A00;
                    C0X0 c0x0A0C = AbstractC22355AkG.A0C(dxi.A01);
                    ThreadKey threadKey = dxi.A0N;
                    c149636y2.A03 = new C149676y6(context, c0x0A0C, threadKey);
                    c149636y2.A08 = DXI.A0L(dxi);
                    c149636y2.A00(C147226ts.A00(DXI.A0B(dxi)).A00(threadKey, false));
                    c149636y2.A0C = true;
                    return new C149696y8(c149636y2);
                }
                Preconditions.checkNotNull(interfaceC165107nL);
                throw C0RU.createAndThrow();
            case 24:
                C148306vn c148306vn = (C148306vn) obj;
                DXI dxi2 = (DXI) this.A00;
                C148316vo c148316voA0E = DXI.A0E(dxi2);
                Preconditions.checkNotNull(c148316voA0E);
                c148306vn.A05 = c148316voA0E;
                c148306vn.A00(dxi2.A02);
                c148306vn.A01(DXI.A0D(dxi2));
                C148686wR c148686wR = dxi2.A0q;
                interfaceC165107nL = c148686wR;
                if (c148686wR != 0) {
                    c148306vn.A06 = c148686wR;
                    c148306vn.A03 = dxi2.A0o;
                    c148306vn.A09 = null;
                    c148306vn.A08 = dxi2.A0Z;
                    c148306vn.A07 = new C148706wT(dxi2.A0N);
                    c148306vn.A02 = DXI.A08(dxi2);
                    c148306vn.A00 = dxi2.A0i;
                    return new C148726wV(c148306vn);
                }
                Preconditions.checkNotNull(interfaceC165107nL);
                throw C0RU.createAndThrow();
            case 25:
                Cr6 cr6 = (Cr6) obj;
                DXI dxi3 = (DXI) this.A00;
                Function0 function0 = dxi3.A0w;
                Preconditions.checkNotNull(function0);
                cr6.A00 = function0;
                Function1 function1 = dxi3.A0y;
                Preconditions.checkNotNull(function1);
                cr6.A02 = function1;
                cr6.A01 = dxi3.A0x;
                return new DZL(cr6);
            case 26:
                C148006vB c148006vB = (C148006vB) obj;
                DXI dxi4 = (DXI) this.A00;
                InterfaceC165107nL interfaceC165107nLA0W = dxi4.A0W();
                interfaceC165107nL = interfaceC165107nLA0W;
                if (interfaceC165107nLA0W != null) {
                    c148006vB.A00 = interfaceC165107nLA0W;
                    c148006vB.A01 = dxi4.A0Y();
                    return new C148096vK(c148006vB);
                }
                Preconditions.checkNotNull(interfaceC165107nL);
                throw C0RU.createAndThrow();
            case 27:
                C149706y9 c149706y9 = (C149706y9) obj;
                c149706y9.A00 = ((DXI) this.A00).A0N;
                return new C149716yA(c149706y9);
            case 28:
                DXI dxi5 = (DXI) this.A00;
                return DXI.A0G(dxi5, dxi5.A0N);
            case 29:
                boolean zA1U = AnonymousClass001.A1U(obj);
                LithoView lithoView = ((StandaloneMediaPickerFragment) this.A00).A01;
                if (lithoView != null) {
                    lithoView.setVisibility(zA1U ? 0 : 4);
                }
                return C0Es.A00;
            case 30:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                if (zA1U2) {
                    ((StandaloneMediaPickerComposerRenderer) this.A00).hdToggleSelectionChangedProxy.A00(zA1U2);
                }
                return C0Es.A00;
            case 31:
                C24750yX.A0G(obj, 0);
                MediaPickerComposerKeyboardFactoryImplementation mediaPickerComposerKeyboardFactoryImplementation = (MediaPickerComposerKeyboardFactoryImplementation) this.A00;
                ((OneLineComposerView) ((C136686aw) mediaPickerComposerKeyboardFactoryImplementation.A03).A00).A0p = new ImagineMetadata(CKZ.A07);
                EBB ebb = mediaPickerComposerKeyboardFactoryImplementation.A04;
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.add(obj);
                ebb.Cv7(C5QV.A0b, builder.build(), null);
                return C0Es.A00;
            case 32:
                Fragment fragment = (Fragment) this.A00;
                View view = fragment.mView;
                if (view != null) {
                    view.post(new RunnableC28603Dde(fragment));
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ((C39195Iiq) this.A00).A0l = C18O.A1T(AnonymousClass001.A01(obj));
                return C0Es.A00;
            case 34:
                C30266EFt c30266EFt = (C30266EFt) obj;
                C24750yX.A0G(c30266EFt, 0);
                C30263EFq c30263EFq = (C30263EFq) this.A00;
                C30266EFt c30266EFt2 = c30263EFq.A00;
                if (c30266EFt2 != null) {
                    c30266EFt2.DGk();
                }
                c30263EFq.A00 = c30266EFt;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                List listA0x = AbstractC22355AkG.A0x(obj);
                MediaViewFragment mediaViewFragment = (MediaViewFragment) this.A00;
                ImmutableList immutableListA08 = MediaViewFragment.A08(mediaViewFragment);
                ArrayList<SharedMedia> arrayListA0t = AnonymousClass001.A0t();
                Iterator<E> it = immutableListA08.iterator();
                while (it.hasNext()) {
                    Object next3 = it.next();
                    if ((next3 instanceof SharedMedia) && next3 != null) {
                        arrayListA0t.add(next3);
                    }
                }
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                for (SharedMedia sharedMedia : arrayListA0t) {
                    Iterator it2 = listA0x.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                            C27249CrN c27249CrN = (C27249CrN) next2;
                            if (!C24750yX.areEqual(c27249CrN.A01, sharedMedia.A03.A02()) || c27249CrN.A00 == sharedMedia.A01) {
                            }
                        } else {
                            next2 = null;
                        }
                    }
                    C27249CrN c27249CrN2 = (C27249CrN) next2;
                    if (c27249CrN2 != null) {
                        arrayListA0t2.add(new SharedMedia(sharedMedia.A02, sharedMedia.A03, sharedMedia.A05, sharedMedia.A04, sharedMedia.A06, sharedMedia.A07, c27249CrN2.A00, sharedMedia.A08));
                    }
                }
                if (!arrayListA0t2.isEmpty()) {
                    InterfaceC44554Kya interfaceC44554Kya = mediaViewFragment.A0S;
                    if (interfaceC44554Kya == null) {
                        str = "galleryMediaModel";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    mediaViewFragment.A0S = interfaceC44554Kya.BM8(arrayListA0t2);
                    C2IO.A01(new RunnableC43001KUb(mediaViewFragment, arrayListA0t2));
                }
                return C0Es.A00;
            case 36:
                ((MediaViewFragment) this.A00).A1T((MediaViewerTheme) obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            default:
                OWE owe = (OWE) this.A00;
                if (owe != null) {
                    owe.DDQ();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                map = (Map) obj;
                i = 0;
                C24750yX.A0G(map, 0);
                MediaViewFragment mediaViewFragment2 = (MediaViewFragment) this.A00;
                if (mediaViewFragment2.A0A != null) {
                    contextRequireContext = mediaViewFragment2.A06;
                    break;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                map = (Map) obj;
                i = 0;
                C24750yX.A0G(map, 0);
                MediaViewFragment mediaViewFragment3 = (MediaViewFragment) this.A00;
                if (mediaViewFragment3.A0A != null) {
                    contextRequireContext = mediaViewFragment3.A06;
                    if (contextRequireContext != null) {
                        str2 = "video/*";
                        strA0c = AnonymousClass001.A0c(AbstractC36434HSp.A00(398), map);
                        String strA0c2 = AnonymousClass001.A0c("save media uri list", map);
                        if (strA0c == null) {
                            Integer num = C0RG.A00;
                            Uri uriA04 = null;
                            try {
                                uriA04 = C0C4.A04(strA0c);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                            DAd.A02(contextRequireContext, DAd.A01(contextRequireContext, new DownloadedMedia(uriA04, num)), str2);
                        } else if (strA0c2 != null) {
                            List listA0w = C18O.A0w(strA0c2, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, i);
                            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                            for (Object obj2 : listA0w) {
                                if (((String) obj2).length() > 0) {
                                    arrayListA0t3.add(obj2);
                                }
                            }
                            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                            Iterator it3 = arrayListA0t3.iterator();
                            while (it3.hasNext()) {
                                String strA0h = AnonymousClass001.A0h(it3);
                                Integer num2 = C0RG.A00;
                                Uri uriA042 = null;
                                try {
                                    uriA042 = C0C4.A04(strA0h);
                                } catch (SecurityException | UnsupportedOperationException unused2) {
                                }
                                Uri uriA01 = DAd.A01(contextRequireContext, new DownloadedMedia(uriA042, num2));
                                if (uriA01 != null) {
                                    arrayListA0t4.add(uriA01);
                                }
                            }
                            DAd.A03(contextRequireContext, str2, arrayListA0t4);
                        } else {
                            AbstractC165617oR.A1T(AbstractC22359AkK.A0s(contextRequireContext), 2132022332);
                        }
                        return C0Es.A00;
                    }
                    str = "themeWrappedContext";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                map = (Map) obj;
                i = 0;
                C24750yX.A0G(map, 0);
                MediaGridViewFragment mediaGridViewFragment = (MediaGridViewFragment) this.A00;
                if (mediaGridViewFragment.A01 != null) {
                    contextRequireContext = mediaGridViewFragment.requireContext();
                    str2 = "image/jpeg";
                    strA0c = AnonymousClass001.A0c(AbstractC36434HSp.A00(398), map);
                    String strA0c22 = AnonymousClass001.A0c("save media uri list", map);
                    if (strA0c == null) {
                    }
                    return C0Es.A00;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                MediaViewerTheme mediaViewerTheme = (MediaViewerTheme) obj;
                MediaGridViewFragment mediaGridViewFragment2 = (MediaGridViewFragment) this.A00;
                if (mediaViewerTheme != null) {
                    int i2 = mediaViewerTheme.A01;
                    int i3 = mediaViewerTheme.A00;
                    View view2 = mediaGridViewFragment2.A00;
                    if (view2 != null) {
                        view2.setBackground(AbstractC22358AkJ.A0V(GradientDrawable.Orientation.TOP_BOTTOM, i2, i3));
                    }
                    C41971Jsi c41971Jsi = mediaGridViewFragment2.A05;
                    if (c41971Jsi == null) {
                        str = "overlayController";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    c41971Jsi.A05(mediaViewerTheme);
                    FragmentActivity activity = mediaGridViewFragment2.getActivity();
                    if (activity != null && (window = activity.getWindow()) != null) {
                        AbstractC272018e.A05(49152);
                        C93774aF.A01(window, i2, i3);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                List listA0x2 = AbstractC22355AkG.A0x(obj);
                C26144CTz c26144CTz = (C26144CTz) this.A00;
                Iterator it4 = c26144CTz.A01.iterator();
                boolean z = false;
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    MediaMessageItem mediaMessageItem = (MediaMessageItem) next4;
                    if (mediaMessageItem instanceof SharedMedia) {
                        Iterator it5 = listA0x2.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                next = it5.next();
                                C27249CrN c27249CrN3 = (C27249CrN) next;
                                SharedMedia sharedMedia2 = (SharedMedia) mediaMessageItem;
                                if (!C24750yX.areEqual(c27249CrN3.A01, sharedMedia2.A03.A02()) || c27249CrN3.A00 == sharedMedia2.A01) {
                                }
                            } else {
                                next = null;
                            }
                        }
                        C27249CrN c27249CrN4 = (C27249CrN) next;
                        if (c27249CrN4 != null) {
                            ArrayList arrayList = c26144CTz.A01;
                            Object obj3 = arrayList.get(i4);
                            C24750yX.A0K(obj3, "null cannot be cast to non-null type com.facebook.messaging.sharedimage.SharedMedia");
                            SharedMedia sharedMedia3 = (SharedMedia) obj3;
                            arrayList.set(i4, new SharedMedia(sharedMedia3.A02, sharedMedia3.A03, sharedMedia3.A05, sharedMedia3.A04, sharedMedia3.A06, sharedMedia3.A07, c27249CrN4.A00, sharedMedia3.A08));
                            z = true;
                        }
                    }
                    i4 = i5;
                }
                if (z) {
                    c26144CTz.A02.DG3(c26144CTz.A01);
                }
                return C0Es.A00;
            case 44:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                Long l = threadSummary != null ? threadSummary.A1Y : null;
                ((C1738389u) this.A00).A0C = l;
                return l;
            case 45:
                c112665PuA0M = (C112665Pu) obj;
                gestureDetector = ((INL) this.A00).A00;
                zOnTouchEvent = gestureDetector.onTouchEvent(c112665PuA0M.A00());
                return Boolean.valueOf(zOnTouchEvent);
            case 46:
                C49412Fr c49412FrA0g = AbstractC22355AkG.A0g(obj);
                C25260BtG c25260BtG = (C25260BtG) this.A00;
                c49412FrA0g.A02(new C29996E4l(c25260BtG, 25), new Object[]{c25260BtG.A06.A03()});
                return C0Es.A00;
            case 47:
                MediaResource mediaResource = (MediaResource) obj;
                C24750yX.A0G(mediaResource, 0);
                JQ6 jq6 = ((C39238IkA) this.A00).A0L;
                if (jq6 != null) {
                    C5QV c5qv = C5QV.A0b;
                    JVP jvp = jq6.A00.A07;
                    if (jvp != null && (c40899JXc = jvp.A00.A0B) != null) {
                        MediaViewFragment mediaViewFragment4 = c40899JXc.A00;
                        InterfaceC36397HQx interfaceC36397HQx = mediaViewFragment4.A0O;
                        if (interfaceC36397HQx != null) {
                            interfaceC36397HQx.CTP(c5qv, mediaResource);
                        }
                        if (mediaViewFragment4.A0A != null) {
                            if (C18N.A1X(C1CO.A08(), 36324634366859026L)) {
                                mediaViewFragment4.A10();
                            }
                        }
                        str = "fbUserSession";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C39238IkA c39238IkA = (C39238IkA) this.A00;
                View viewA04 = c39238IkA.A04();
                if (viewA04 instanceof C39242IkF) {
                    ((C39242IkF) viewA04).A01(c39238IkA.A0P, null, true, c39238IkA.A0d);
                }
                return C0Es.A00;
            case 49:
                String str4 = (String) obj;
                if (str4 != null) {
                    SIZ.A00((SIZ) this.A00, null, null, str4, true, true);
                }
                return C0Es.A00;
        }
    }
}
