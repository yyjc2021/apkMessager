package p000X;

import com.facebook.messaging.neue.contactpicker.ContactPickerParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Comparator;

/* renamed from: X.HFk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C36120HFk implements Comparator {
    public FhC A00;
    public ContactPickerParams A01;

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        InterfaceC36419HRz interfaceC36419HRz = (InterfaceC36419HRz) obj;
        InterfaceC36419HRz interfaceC36419HRz2 = (InterfaceC36419HRz) obj2;
        Preconditions.checkNotNull(interfaceC36419HRz);
        Preconditions.checkNotNull(interfaceC36419HRz2);
        ImmutableList immutableList = this.A01.A06;
        boolean zContains = immutableList == null ? false : immutableList.contains(this.A00.A00(interfaceC36419HRz));
        ImmutableList immutableList2 = this.A01.A06;
        if (zContains == (immutableList2 == null ? false : immutableList2.contains(this.A00.A00(interfaceC36419HRz2)))) {
            return 0;
        }
        return zContains ? -1 : 1;
    }
}
