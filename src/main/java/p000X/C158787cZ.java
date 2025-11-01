package p000X;

import com.facebook.messaging.photos.service.MediaMessageItem;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.7cZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158787cZ implements InterfaceC44554Kya {
    public MediaMessageItem A00;

    @Override // p000X.InterfaceC44554Kya
    public ImmutableList AWC() {
        return AbstractC93734aB.A0y(this.A00);
    }

    @Override // p000X.InterfaceC44554Kya
    public ImmutableList BB1() {
        return AbstractC93734aB.A0y(this.A00);
    }

    @Override // p000X.InterfaceC44554Kya
    public InterfaceC44554Kya BM8(List list) {
        Object next;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C24750yX.areEqual(((MediaMessageItem) next).AyR(), this.A00.AyR())) {
                break;
            }
        }
        MediaMessageItem mediaMessageItem = (MediaMessageItem) next;
        if (mediaMessageItem == null) {
            mediaMessageItem = this.A00;
        }
        C24750yX.A0G(mediaMessageItem, 1);
        C158787cZ c158787cZ = new C158787cZ();
        c158787cZ.A00 = mediaMessageItem;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c158787cZ;
    }

    @Override // p000X.InterfaceC44554Kya
    public boolean isEmpty() {
        return false;
    }
}
