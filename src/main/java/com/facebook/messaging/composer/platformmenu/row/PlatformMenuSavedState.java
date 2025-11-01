package com.facebook.messaging.composer.platformmenu.row;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C22441Alg;
import p000X.C24750yX;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class PlatformMenuSavedState implements Parcelable {
    public static final Parcelable.Creator CREATOR = C22441Alg.A01(69);
    public ThreadKey A00;
    public Stack A01;
    public boolean A02;

    public PlatformMenuSavedState(ThreadKey threadKey, Stack stack, boolean z) {
        C18P.A1I(stack, threadKey);
        this.A01 = stack;
        this.A00 = threadKey;
        this.A02 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        Stack stack = this.A01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        while (!stack.isEmpty()) {
            Object objPop = stack.pop();
            C24750yX.A0C(objPop);
            List list = (List) objPop;
            C24750yX.A0G(list, 1);
            PlatformMenuRowList platformMenuRowList = new PlatformMenuRowList();
            platformMenuRowList.A00 = list;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(platformMenuRowList);
        }
        parcel.writeTypedList(arrayListA0t);
        parcel.writeParcelable(this.A00, i);
        parcel.writeInt(this.A02 ? 1 : 0);
    }
}
