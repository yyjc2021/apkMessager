package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.plugins.moredrawer.keyboard.MoreDrawerComposerKeyboardFactoryImplementation;
import com.facebook.messaging.media.plugins.mediapicker.composerkeyboard.MediaPickerComposerKeyboardFactoryImplementation;
import com.facebook.messaging.media.swipeablemediatray.SwipeableMediaTrayContainerView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IYJ extends C7TS {

    /* renamed from: $t */
    public final int f2255$t;
    public final Object A00;

    public IYJ(Object obj, int i) {
        this.f2255$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C7TS
    public /* bridge */ /* synthetic */ InterfaceC164997nA A00() {
        if (this.f2255$t != 0) {
            FbUserSession fbUserSession = ((MediaPickerComposerKeyboardFactoryImplementation) this.A00).A02;
            C24750yX.A0G(fbUserSession, 1);
            C38763IYa c38763IYa = new C38763IYa();
            c38763IYa.A00 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c38763IYa;
        }
        MoreDrawerComposerKeyboardFactoryImplementation moreDrawerComposerKeyboardFactoryImplementation = (MoreDrawerComposerKeyboardFactoryImplementation) this.A00;
        FbUserSession fbUserSession2 = moreDrawerComposerKeyboardFactoryImplementation.A01;
        C4MP c4mp = (C4MP) C273418w.A0D(moreDrawerComposerKeyboardFactoryImplementation.A03);
        InterfaceC161457h9 interfaceC161457h9 = moreDrawerComposerKeyboardFactoryImplementation.A05;
        C136706ay c136706ay = moreDrawerComposerKeyboardFactoryImplementation.A04;
        AbstractC90674Kz abstractC90674Kz = moreDrawerComposerKeyboardFactoryImplementation.A02;
        AbstractC272018e.A0F(c4mp);
        try {
            AbstractC22363AkO.A1U(fbUserSession2, interfaceC161457h9, c136706ay, abstractC90674Kz);
            C38765IYc c38765IYc = new C38765IYc();
            c38765IYc.A00 = fbUserSession2;
            c38765IYc.A02 = C273318u.A00(492);
            HTL htlA0H = AbstractC22355AkG.A0H(493);
            MigColorScheme migColorSchemeB0P = c136706ay.A00.A0P.B0P();
            c38765IYc.A06 = migColorSchemeB0P;
            c38765IYc.A05 = interfaceC161457h9;
            c38765IYc.A01 = abstractC90674Kz;
            c38765IYc.A03 = htlA0H.A0J(fbUserSession2, migColorSchemeB0P);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c38765IYc;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    @Override // p000X.C7TS
    public String A02() {
        return this.f2255$t != 0 ? "swipeable_media_tray_popup" : "more_drawer_tray";
    }

    @Override // p000X.C7TS
    public String A03() {
        return this.f2255$t != 0 ? "gallery" : "more_drawer";
    }

    @Override // p000X.C7TS
    public /* bridge */ /* synthetic */ void A04(InterfaceC164997nA interfaceC164997nA) {
        if (this.f2255$t != 0) {
            AbstractC42536KBi abstractC42536KBi = (AbstractC42536KBi) interfaceC164997nA;
            C24750yX.A0G(abstractC42536KBi, 0);
            MediaPickerComposerKeyboardFactoryImplementation mediaPickerComposerKeyboardFactoryImplementation = (MediaPickerComposerKeyboardFactoryImplementation) this.A00;
            DO6 do6 = new DO6(mediaPickerComposerKeyboardFactoryImplementation);
            View view = abstractC42536KBi.A00;
            if (view == null) {
                throw AnonymousClass001.A0O();
            }
            SwipeableMediaTrayContainerView swipeableMediaTrayContainerView = ((IYR) view).A01;
            swipeableMediaTrayContainerView.A07 = do6;
            swipeableMediaTrayContainerView.A0U().A0Z = do6;
            C0X0 c0x0 = mediaPickerComposerKeyboardFactoryImplementation.A01;
            C24750yX.A0G(c0x0, 0);
            View view2 = abstractC42536KBi.A00;
            if (view2 == null) {
                throw AnonymousClass001.A0O();
            }
            ((IYR) view2).A01.A0W(c0x0);
        }
    }
}
