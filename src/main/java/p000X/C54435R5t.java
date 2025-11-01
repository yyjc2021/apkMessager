package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.R5t, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54435R5t implements InterfaceC55909RsB {
    public final HashMap A00 = AnonymousClass001.A0w();

    @Override // p000X.InterfaceC55909RsB
    public void A5k(C53912QiU c53912QiU, MediaEffect mediaEffect, String str, String str2) {
    }

    @Override // p000X.InterfaceC55909RsB
    public void CoV(C53912QiU c53912QiU, MediaEffect mediaEffect, String str, String str2) {
    }

    @Override // p000X.InterfaceC55909RsB
    public boolean DHz(C53912QiU c53912QiU) {
        C24750yX.A0G(c53912QiU, 0);
        HashMap map = this.A00;
        if (map.isEmpty()) {
            return false;
        }
        Iterator itA10 = AnonymousClass001.A10(map);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            String strA0j = AnonymousClass001.A0j(entryA13);
            entryA13.getValue();
            InterfaceC55858RrB interfaceC55858RrB = c53912QiU.A02;
            if (interfaceC55858RrB != null) {
                interfaceC55858RrB.CqF(strA0j);
            }
        }
        map.clear();
        return true;
    }

    @Override // p000X.InterfaceC55909RsB
    public boolean isEffectSupported(MediaEffect mediaEffect) {
        return false;
    }
}
