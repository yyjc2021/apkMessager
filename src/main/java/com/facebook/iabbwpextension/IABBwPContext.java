package com.facebook.iabbwpextension;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.browser.iabcontext.IabCommonTrait;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC52926Pvo;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.AnonymousClass177;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C54144QqG;
import p000X.MJC;

/* loaded from: classes9.dex */
public final class IABBwPContext extends C0JW implements Parcelable, IabCommonTrait {
    public static final Parcelable.Creator CREATOR = new C54144QqG(27);
    public IABBwPExtension A00;
    public ImmutableList A01;
    public Integer A02;
    public String A03;
    public List A04;

    @Override // com.facebook.browser.iabcontext.IabCommonTrait
    public List Aem() {
        return this.A04;
    }

    @Override // com.facebook.browser.iabcontext.IabCommonTrait
    public Integer AgX() {
        return this.A02;
    }

    @Override // com.facebook.browser.iabcontext.IabCommonTrait
    public /* bridge */ /* synthetic */ List AlT() {
        return this.A01;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IABBwPContext) {
                IABBwPContext iABBwPContext = (IABBwPContext) obj;
                if (!C24750yX.areEqual(this.A04, iABBwPContext.A04) || !C24750yX.areEqual(this.A01, iABBwPContext.A01) || !C24750yX.areEqual(this.A00, iABBwPContext.A00) || !C24750yX.areEqual(this.A03, iABBwPContext.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A01, C18N.A06(this.A04)) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A04(this.A03);
    }

    public String toString() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("type", AbstractC52926Pvo.A00(this.A02));
        jSONObjectA15.put("click_ids", new JSONArray((Collection) this.A04));
        ImmutableList immutableList = this.A01;
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((MJC) it.next()).value);
        }
        jSONObjectA15.put("eligible_experience_types", new JSONArray((Collection) arrayListA1R));
        return C24750yX.A03(jSONObjectA15);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeStringList(this.A04);
        parcel.writeSerializable(this.A01);
        IABBwPExtension iABBwPExtension = this.A00;
        if (iABBwPExtension == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            iABBwPExtension.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A03);
    }
}
