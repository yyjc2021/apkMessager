package p000X;

import com.facebook.messaging.neue.contactpicker.ContactPickerParams;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fly, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33222Fly {
    public static ContactPickerParams A00(FL0 fl0, ImmutableList immutableList, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        ContactPickerParams contactPickerParams = new ContactPickerParams();
        contactPickerParams.A0E = z3;
        contactPickerParams.A0F = false;
        contactPickerParams.A0G = z4;
        contactPickerParams.A0H = false;
        contactPickerParams.A0A = z;
        contactPickerParams.A0I = false;
        contactPickerParams.A0J = z5;
        contactPickerParams.A0K = true;
        contactPickerParams.A03 = fl0;
        contactPickerParams.A09 = null;
        contactPickerParams.A06 = immutableList;
        contactPickerParams.A07 = null;
        contactPickerParams.A08 = null;
        contactPickerParams.A05 = null;
        contactPickerParams.A01 = null;
        contactPickerParams.A02 = null;
        contactPickerParams.A04 = null;
        contactPickerParams.A00 = -1L;
        contactPickerParams.A0B = false;
        contactPickerParams.A0D = z2;
        contactPickerParams.A0C = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return contactPickerParams;
    }
}
