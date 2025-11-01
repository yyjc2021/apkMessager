package p000X;

import com.facebook.messaging.photos.service.MediaMessageItem;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.7cY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158777cY implements InterfaceC44554Kya {
    public ImmutableList A00;

    @Override // p000X.InterfaceC44554Kya
    public ImmutableList AWC() {
        return this.A00;
    }

    @Override // p000X.InterfaceC44554Kya
    public ImmutableList BB1() {
        ImmutableList immutableListReverse = this.A00.reverse();
        C24750yX.A0C(immutableListReverse);
        return immutableListReverse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC44554Kya
    public InterfaceC44554Kya BM8(List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = this.A00.iterator();
        while (it.hasNext()) {
            MediaMessageItem mediaMessageItem = (MediaMessageItem) it.next();
            Iterator it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    Object next = it2.next();
                    if (C24750yX.areEqual(((MediaMessageItem) next).AyR(), mediaMessageItem.AyR())) {
                        if (next != 0) {
                            mediaMessageItem = next;
                        }
                    }
                }
            }
            C24750yX.A0F(mediaMessageItem);
            arrayListA0t.add(mediaMessageItem);
        }
        C158777cY c158777cY = new C158777cY();
        c158777cY.A00 = C18N.A0d(arrayListA0t);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c158777cY;
    }

    @Override // p000X.InterfaceC44554Kya
    public boolean isEmpty() {
        return this.A00.isEmpty();
    }
}
