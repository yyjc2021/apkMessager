package p000X;

import com.facebook.xapp.messaging.threadview.model.groupedmessages.GroupedMessageForwardMetadata;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.5WZ */
/* loaded from: classes4.dex */
public final class C5WZ extends C79K {
    public Photo A00;
    public final ImmutableList A01;
    public final InterfaceC21902AcM A02;

    public C5WZ(C118365ha c118365ha) {
        super(c118365ha);
        this.A02 = C5W3.A0I;
        this.A01 = c118365ha.A00;
    }

    @Override // p000X.AbstractC187088rA
    public /* bridge */ /* synthetic */ AbstractC187598s8 A05() {
        return new C118365ha(this);
    }

    @Override // p000X.C79K, p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj instanceof C5WZ;
    }

    @NeverInline
    public final Photo A08() {
        return (Photo) AbstractC12100Xa.A0V(this.A01);
    }

    public final C5WZ A09(String str) {
        GroupedMessageForwardMetadata groupedMessageForwardMetadata;
        List list;
        String strA0w;
        ImmutableList immutableList = this.A01;
        if (immutableList.size() == 1) {
            return this;
        }
        Iterator<E> it = immutableList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (C24750yX.areEqual(((Photo) it.next()).A0D, str)) {
                break;
            }
            i++;
        }
        if (i == -1 || (groupedMessageForwardMetadata = (GroupedMessageForwardMetadata) B09(C130796Dj.A00)) == null || (list = groupedMessageForwardMetadata.A01) == null || (strA0w = C18N.A0w(list, i)) == null) {
            return null;
        }
        long jA07 = AnonymousClass001.A07(groupedMessageForwardMetadata.A02.get(i));
        C118365ha c118365ha = new C118365ha(this);
        c118365ha.A00 = AbstractC93734aB.A0y(immutableList.get(i));
        c118365ha.A08 = strA0w;
        c118365ha.A02 = jA07;
        return new C5WZ(c118365ha);
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A02;
    }

    @Override // p000X.C79K, p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C5WZ) {
                C5WZ c5wz = (C5WZ) obj;
                if (!C24750yX.areEqual(this.A01, c5wz.A01) || !C24750yX.areEqual(((C79K) this).A01, ((C79K) c5wz).A01) || !C24750yX.areEqual(((C79K) this).A00, ((C79K) c5wz).A00) || !super.equals(obj)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C79K, p000X.AbstractC187088rA
    public int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + this.A01.hashCode()) * 31) + ((C79K) this).A01.hashCode()) * 31;
        String str = ((C79K) this).A00;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // p000X.C79K, p000X.AbstractC187088rA
    public String toString() {
        ImmutableList immutableList = this.A01;
        String strA0b = AbstractC12100Xa.A0b(", ", "[", "]", immutableList, C160957gL.A00, 3);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[PhotoMessage photoCount=");
        sbA0k.append(immutableList.size());
        sbA0k.append(", photos=");
        sbA0k.append(strA0b);
        sbA0k.append(", super=");
        sbA0k.append(super.toString());
        return C18P.A0p(sbA0k);
    }
}
