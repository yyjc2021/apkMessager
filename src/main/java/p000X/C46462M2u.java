package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.store.StickerStoreFragment;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.M2u, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46462M2u extends AbstractC40249J6m {
    public final /* synthetic */ StickerStoreFragment A00;
    public final /* synthetic */ List A01;

    public C46462M2u(StickerStoreFragment stickerStoreFragment, List list) {
        this.A00 = stickerStoreFragment;
        this.A01 = list;
    }

    @Override // p000X.AbstractC40249J6m
    public void A00(TitleBarButtonSpec titleBarButtonSpec) {
        int i = titleBarButtonSpec.A06;
        if (i == 1) {
            StickerStoreFragment stickerStoreFragment = this.A00;
            ImmutableList immutableListA02 = StickerStoreFragment.A02(stickerStoreFragment);
            ImmutableList immutableListA03 = StickerStoreFragment.A03(stickerStoreFragment);
            ImmutableList.Builder builder = ImmutableList.builder();
            builder.addAll(immutableListA02);
            ImmutableList immutableListA022 = C1C4.A02(builder, immutableListA03);
            stickerStoreFragment.A0J = true;
            InterfaceC50571OZg.A00(stickerStoreFragment, new TitleBarButtonSpec[]{stickerStoreFragment.A0D});
            StickerStoreFragment.A07(stickerStoreFragment, immutableListA022, true);
            return;
        }
        if (i == 2) {
            StickerStoreFragment stickerStoreFragment2 = this.A00;
            LJK ljk = stickerStoreFragment2.A09;
            if (ljk.A07) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (int i2 = 0; i2 < ljk.getCount(); i2++) {
                    arrayListA0t.add(ljk.getItem(i2));
                }
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                LinkedHashMap linkedHashMapA102 = C18N.A10();
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    StickerPack stickerPack = (StickerPack) it.next();
                    LinkedHashMap linkedHashMap = stickerStoreFragment2.A0G;
                    String str = stickerPack.A0B;
                    if (linkedHashMap.containsKey(str)) {
                        linkedHashMapA10.put(str, stickerPack);
                    } else if (stickerStoreFragment2.A0H.containsKey(str)) {
                        linkedHashMapA102.put(str, stickerPack);
                    }
                }
                stickerStoreFragment2.A0G = linkedHashMapA10;
                stickerStoreFragment2.A0H = linkedHashMapA102;
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelableArrayList("stickerPacks", AbstractC29301Ir.A02(arrayListA0t));
                BlueServiceOperationFactory blueServiceOperationFactory = stickerStoreFragment2.A06;
                AnonymousClass066.A00(blueServiceOperationFactory);
                CallerContext callerContext = StickerStoreFragment.A0V;
                FbUserSession fbUserSession = stickerStoreFragment2.A04;
                AnonymousClass066.A00(fbUserSession);
                C1E6.A0D(LFk.A00(stickerStoreFragment2, 49), C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, callerContext, blueServiceOperationFactory, AbstractC93724aA.A00(49), 1291878730), true));
            }
            List list = this.A01;
            stickerStoreFragment2.A0J = false;
            InterfaceC50571OZg.A00(stickerStoreFragment2, new TitleBarButtonSpec[]{stickerStoreFragment2.A0E});
            StickerStoreFragment.A07(stickerStoreFragment2, list, false);
        }
    }
}
