package p000X;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.composer.gallery.event.GalleryOpenedEvent;
import com.facebook.xapp.messaging.composer.gallery.event.SelectionChangedGalleryEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryCloseLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryDeselectLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryEditClickLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GallerySelectLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GallerySendClickLoggingEvent;
import com.facebook.xapp.messaging.composer.userflow.event.ComposeMessageUserFlowEvent;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.6y3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC149646y3 {
    public static final String A01 = AbstractC147366u7.A00(C0RG.A0Y);
    public static final InterfaceC163017jl A00 = C149656y4.A00;

    public static final void A00(FbUserSession fbUserSession, C113775Vj c113775Vj, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, AnonymousClass776 anonymousClass776, C149686y7 c149686y7, C70F c70f, C8AO c8ao, C8AN c8an, InterfaceC36410HRk interfaceC36410HRk, String str, int i, boolean z) {
        C24750yX.A0G(c137236bs, 0);
        C18Q.A0J(1, c8an, c8ao, anonymousClass776, fbUserSession);
        C24750yX.A0G(str, 6);
        C24750yX.A0G(c70f, 12);
        ImmutableList immutableList = anonymousClass776.A00;
        int size = immutableList.size();
        boolean z2 = anonymousClass776.A05;
        GallerySendClickLoggingEvent gallerySendClickLoggingEvent = new GallerySendClickLoggingEvent();
        gallerySendClickLoggingEvent.A00 = size;
        gallerySendClickLoggingEvent.A01 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, gallerySendClickLoggingEvent);
        boolean z3 = anonymousClass776.A04;
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            GalleryMediaItem galleryMediaItem = (GalleryMediaItem) it.next();
            C24750yX.A0F(galleryMediaItem);
            builder.add((Object) C7VJ.A00(galleryMediaItem, z3));
        }
        ArrayList arrayListA00 = c8ao.A00(C7VL.A00(fbUserSession, C1C4.A01(builder), z), false);
        ((A1J) C272118f.A01(69379)).A01(fbUserSession, c113775Vj, c137236bs, c8an, C80L.A05, str, arrayListA00, C18O.A0x(C1296468p.A00, new C143026mR(anonymousClass776.A01, C0RG.A00, false)), new C22405Al5(interfaceC36410HRk, 6), i);
        if (anonymousClass776.A06 && anonymousClass776.A03) {
            A02(interfaceC1518978u, c137236bs, c149686y7, c70f);
        }
    }

    public static final void A01(FbUserSession fbUserSession, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, C149686y7 c149686y7, C70F c70f) {
        RecyclerView recyclerViewA02;
        View rootView;
        ViewGroup viewGroup;
        C24750yX.A0G(c137236bs, 0);
        C18O.A1M(fbUserSession, 1, c70f);
        if (c70f.A06) {
            A02(interfaceC1518978u, c137236bs, c149686y7, c70f);
            return;
        }
        AbstractC93754aD.A1I(c137236bs, C80L.A05);
        C157887an c157887an = new C157887an(c70f);
        c157887an.A06 = true;
        interfaceC1518978u.Cvj(new C70F(c157887an));
        AbstractC167517se.A02(c137236bs, AbstractC26589CgE.A00(COL.A02, InterfaceC165087nJ.A00, RegularImmutableMap.A03));
        GalleryOpenedEvent galleryOpenedEvent = new GalleryOpenedEvent();
        galleryOpenedEvent.A01 = false;
        galleryOpenedEvent.A00 = "GalleryOpenedEvent";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, galleryOpenedEvent);
        if (c149686y7 != null) {
            LithoView lithoView = c149686y7.A00;
            if (lithoView != null) {
                lithoView.setVisibility(0);
            } else {
                C52082Sn c52082Sn = c149686y7.A03.A01;
                if (c52082Sn == null || (recyclerViewA02 = c52082Sn.A02()) == null || (rootView = recyclerViewA02.getRootView()) == null || (viewGroup = (ViewGroup) rootView.findViewById(R.id._name_removed__res_0x7f0b0f02)) == null) {
                    return;
                }
                int iA06 = AbstractC43351vP.A06(c149686y7.A01, StringTreeSet.OFFSET_BASE_ENCODING);
                LithoView lithoView2 = new LithoView(viewGroup.getContext(), (AttributeSet) null);
                lithoView2.setBackground(new ColorDrawable(iA06));
                lithoView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                lithoView2.setOnTouchListener(new A8D(c149686y7, 1));
                viewGroup.addView(lithoView2);
                c149686y7.A00 = lithoView2;
            }
            C143536nK c143536nK = c149686y7.A03.A02;
            if (c143536nK != null) {
                RecyclerView recyclerViewA022 = c143536nK.A05.A02();
                if (recyclerViewA022 != null) {
                    recyclerViewA022.suppressLayout(true);
                }
                c143536nK.A04 = true;
            }
        }
    }

    public static final void A02(InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, C149686y7 c149686y7, C70F c70f) {
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0G(c70f, 3);
        if (c70f.A06) {
            C157887an c157887an = new C157887an(c70f);
            c157887an.A06 = false;
            interfaceC1518978u.Cvj(new C70F(c157887an));
            AbstractC167517se.A02(c137236bs, new ComposeMessageUserFlowEvent(C80L.A05, C0RG.A01, C0RG.A00));
            AbstractC167517se.A02(c137236bs, GalleryCloseLoggingEvent.A00);
            if (c149686y7 != null) {
                AbstractC93754aD.A17(c149686y7.A00);
                C143536nK c143536nK = c149686y7.A03.A02;
                if (c143536nK != null) {
                    c143536nK.A00(false);
                }
            }
        }
    }

    public static final void A03(C137236bs c137236bs, C22423AlN c22423AlN, InterfaceC163027jm interfaceC163027jm, AnonymousClass774 anonymousClass774, InterfaceC12750aj interfaceC12750aj) {
        C24750yX.A0G(c137236bs, 0);
        C18Q.A0J(1, anonymousClass774, interfaceC163027jm, interfaceC12750aj, c22423AlN);
        GalleryMediaItem galleryMediaItem = anonymousClass774.A00;
        if (!c22423AlN.A00(galleryMediaItem) || galleryMediaItem == null) {
            C18960nH.A0O("GalleryPlugin", "Cannot edit selected mediaItem=%s", galleryMediaItem);
            return;
        }
        boolean z = anonymousClass774.A03;
        GalleryEditClickLoggingEvent galleryEditClickLoggingEvent = new GalleryEditClickLoggingEvent();
        galleryEditClickLoggingEvent.A00 = galleryMediaItem;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, galleryEditClickLoggingEvent);
        Bundle bundleAJf = interfaceC163027jm.AJf(galleryMediaItem, anonymousClass774.A01, z, anonymousClass774.A04);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putAll(bundleAJf);
        bundleA0G.putSerializable(C18M.A00(19), Boolean.valueOf(AbstractC40721qH.A00(c137236bs.A00)));
        ((InterfaceC164507mI) interfaceC12750aj.get()).BdN(bundleA0G, c137236bs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A04(C137236bs c137236bs, SelectionChangedGalleryEvent selectionChangedGalleryEvent, C146906tL c146906tL) {
        GallerySelectLoggingEvent gallerySelectLoggingEvent;
        AbstractC93764aE.A13(c137236bs, selectionChangedGalleryEvent, c146906tL);
        int i = selectionChangedGalleryEvent.A01;
        if (i > 0) {
            AbstractC93754aD.A1I(c137236bs, C80L.A05);
        }
        int i2 = selectionChangedGalleryEvent.A00;
        GalleryMediaItem galleryMediaItem = selectionChangedGalleryEvent.A02;
        boolean z = galleryMediaItem.A0B;
        Number number = (Number) c146906tL.A00;
        if (z) {
            c146906tL.A00 = number != null ? Integer.valueOf(number.intValue() + 1) : null;
            GallerySelectLoggingEvent gallerySelectLoggingEvent2 = new GallerySelectLoggingEvent();
            gallerySelectLoggingEvent2.A00 = i2;
            gallerySelectLoggingEvent2.A02 = galleryMediaItem;
            gallerySelectLoggingEvent2.A01 = i;
            gallerySelectLoggingEvent = gallerySelectLoggingEvent2;
        } else {
            c146906tL.A00 = number != null ? Integer.valueOf(number.intValue() - 1) : null;
            GalleryDeselectLoggingEvent galleryDeselectLoggingEvent = new GalleryDeselectLoggingEvent();
            galleryDeselectLoggingEvent.A00 = i2;
            galleryDeselectLoggingEvent.A02 = galleryMediaItem;
            galleryDeselectLoggingEvent.A01 = i;
            gallerySelectLoggingEvent = galleryDeselectLoggingEvent;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, gallerySelectLoggingEvent);
    }
}
