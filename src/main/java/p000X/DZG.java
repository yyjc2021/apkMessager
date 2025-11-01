package p000X;

import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerLoggingEvent;
import com.facebook.xapp.messaging.composer.stickersearch.event.ActivateStickerSearch;
import com.facebook.xapp.messaging.composer.stickersearch.event.StickerClickEvent;
import com.facebook.xapp.messaging.contentsearch.events.ContentSearchLoggingEvent;
import com.facebook.xapp.messaging.contentsearch.events.ContentSearchOnRanQueryEvent;
import com.facebook.xapp.messaging.contentsearch.events.ContentSearchStartedEvent;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DZG implements InterfaceC164527mK {
    public C146906tL A00;
    public EC8 A01;
    public C147136ti A02;
    public HashSet A03;
    public boolean A04;

    private void A00() {
        if (this.A04) {
            return;
        }
        C146906tL c146906tL = this.A00;
        EC8 ec8 = this.A01;
        boolean zA0V = C24750yX.A0V(c146906tL, ec8);
        c146906tL.A00 = new C167927tO(ec8, (ExecutorService) C272118f.A01(16421), C170927yS.A00);
        this.A04 = zA0V;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A03;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{ContentSearchOnRanQueryEvent.class, ContentSearchStartedEvent.class, ActivateStickerSearch.class, ActivateEvent.class, StickerClickEvent.class, AnonymousClass755.class, BackPressEvent.class});
        this.A03 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "StickerSearchPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        ImmutableList immutableListM410of;
        ComposerEvent stickerLoggingEvent;
        if (composerEvent instanceof BackPressEvent) {
            A00();
            C147136ti c147136ti = this.A02;
            DX9 dx9 = (DX9) InterfaceC1518978u.A00(interfaceC1518978u, DX9.class);
            AbstractC93764aE.A0j(0, c137236bs, c147136ti, dx9);
            if (dx9.A01) {
                COQ coq = COQ.A04;
                ImmutableMap immutableMapM424of = ImmutableMap.m424of((Object) "composer_surface", (Object) "row_selector");
                C24750yX.A0C(immutableMapM424of);
                AbstractC167517se.A02(c137236bs, new StickerLoggingEvent(coq, immutableMapM424of));
                interfaceC1518978u.Cvj(new DX9("", false));
                AbstractC167517se.A00(c137236bs);
                return;
            }
            return;
        }
        if (composerEvent instanceof ActivateStickerSearch) {
            A00();
            ActivateStickerSearch activateStickerSearch = (ActivateStickerSearch) composerEvent;
            DX9 dx92 = (DX9) InterfaceC1518978u.A00(interfaceC1518978u, DX9.class);
            C18Q.A0J(0, c137236bs, activateStickerSearch, dx92, this.A02);
            if (dx92.A01) {
                return;
            }
            String str = activateStickerSearch.A00;
            C2N6.A07(str, "initialSearchQuery");
            interfaceC1518978u.Cvj(new DX9(str, true));
            stickerLoggingEvent = AbstractC26589CgE.A00(COQ.A09, InterfaceC165087nJ.A00, RegularImmutableMap.A03);
        } else {
            if (composerEvent instanceof ActivateEvent) {
                A00();
                C147136ti c147136ti2 = this.A02;
                DX9 dx93 = (DX9) InterfaceC1518978u.A00(interfaceC1518978u, DX9.class);
                AbstractC93764aE.A0j(0, c137236bs, c147136ti2, dx93);
                if (dx93.A01) {
                    COQ coq2 = COQ.A04;
                    ImmutableMap immutableMapM424of2 = ImmutableMap.m424of((Object) "composer_surface", (Object) "row_selector");
                    C24750yX.A0C(immutableMapM424of2);
                    AbstractC167517se.A02(c137236bs, new StickerLoggingEvent(coq2, immutableMapM424of2));
                    interfaceC1518978u.Cvj(new DX9("", false));
                    return;
                }
                return;
            }
            if (composerEvent instanceof StickerClickEvent) {
                A00();
                StickerClickEvent stickerClickEvent = (StickerClickEvent) composerEvent;
                C147136ti c147136ti3 = this.A02;
                EC8 ec8 = (EC8) this.A00.A00;
                C24750yX.A0G(c137236bs, 0);
                C18Q.A0W(stickerClickEvent, c147136ti3, ec8);
                Sticker sticker = stickerClickEvent.A00;
                ec8.add(sticker);
                AbstractC167517se.A02(c137236bs, C7VP.A00(C0RG.A01));
                C6FP c6fp = new C6FP();
                String str2 = sticker.A0D;
                c6fp.A05(str2);
                c6fp.A00 = sticker;
                Integer num = C0RG.A00;
                AbstractC167517se.A02(c137236bs, AbstractC1519979g.A00(c6fp, AbstractC147366u7.A00(num), null));
                immutableListM410of = C18N.A0c();
                AbstractC93754aD.A1K(num, str2);
            } else {
                if (composerEvent instanceof ContentSearchOnRanQueryEvent) {
                    A00();
                    C24750yX.A0I(composerEvent, this.A02);
                    return;
                }
                if (composerEvent instanceof ContentSearchStartedEvent) {
                    A00();
                    ContentSearchStartedEvent contentSearchStartedEvent = (ContentSearchStartedEvent) composerEvent;
                    boolean zA0V = C24750yX.A0V(c137236bs, contentSearchStartedEvent);
                    if (contentSearchStartedEvent.A00 != C0RG.A00) {
                        return;
                    }
                    COQ coq3 = COQ.A0E;
                    ImmutableMap immutableMap = RegularImmutableMap.A03;
                    C24750yX.A0G(immutableMap, zA0V ? 1 : 0);
                    stickerLoggingEvent = new StickerLoggingEvent(coq3, immutableMap);
                } else {
                    if (!(composerEvent instanceof AnonymousClass755)) {
                        return;
                    }
                    A00();
                    AnonymousClass755 anonymousClass755 = (AnonymousClass755) composerEvent;
                    AbstractC93764aE.A13(c137236bs, anonymousClass755, this.A02);
                    Integer num2 = anonymousClass755.A01;
                    Integer num3 = C0RG.A00;
                    if (num2 != num3) {
                        return;
                    }
                    immutableListM410of = anonymousClass755.A00;
                    if (immutableListM410of == null) {
                        immutableListM410of = ImmutableList.m410of();
                    }
                    C24750yX.A0F(immutableListM410of);
                    AbstractC93754aD.A1L(num3, immutableListM410of);
                }
            }
            ContentSearchLoggingEvent contentSearchLoggingEvent = new ContentSearchLoggingEvent();
            contentSearchLoggingEvent.A00 = immutableListM410of;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            stickerLoggingEvent = contentSearchLoggingEvent;
        }
        AbstractC167517se.A02(c137236bs, stickerLoggingEvent);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A00();
    }
}
