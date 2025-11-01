package p000X;

import com.facebook.stickers.keyboardls.stickerpacktab.plugins.core.tabs.StickerPackTabsImplementation;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.SjR, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57239SjR {
    public TAE A00;

    public void A00() {
        C58573TUz c58573TUz = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c58573TUz.A04;
        c1ye.A05("stickers.keyboardls.tabs.StickerTabsInterfaceSpec", "refreshStickerTabSectionInfo");
        try {
            if (C58573TUz.A06(c58573TUz)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("stickers.keyboardls.stickerpacktab.core.tabs.StickerPackTabsImplementation", "refreshStickerTabSectionInfo");
                try {
                    try {
                        StickerPackTabsImplementation.A01(c58573TUz.A08, c58573TUz.A0A);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
