package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.net.Uri;
import android.util.AttributeSet;

/* renamed from: X.OuW, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51511OuW extends AbstractC53780Qb1 {
    public Intent A00;
    public String A01;

    @Override // p000X.AbstractC53780Qb1
    public void A03(Context context, AttributeSet attributeSet) {
        boolean zA0Q = C24750yX.A0Q(0, context, attributeSet);
        super.A03(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, QD5.A00);
        C24750yX.A0C(typedArrayObtainAttributes);
        String string = typedArrayObtainAttributes.getString(4);
        String strA0o = string != null ? AbstractC50866Og1.A0o(context, string) : null;
        Intent intent = this.A00;
        if (intent == null) {
            intent = new Intent();
            this.A00 = intent;
        }
        intent.setPackage(strA0o);
        String string2 = typedArrayObtainAttributes.getString(0);
        if (string2 != null) {
            if (string2.charAt(0) == '.') {
                string2 = AbstractC10760Rg.A0Z(context.getPackageName(), string2);
            }
            ComponentName componentName = new ComponentName(context, string2);
            Intent intent2 = this.A00;
            if (intent2 == null) {
                intent2 = new Intent();
                this.A00 = intent2;
            }
            intent2.setComponent(componentName);
        }
        String string3 = typedArrayObtainAttributes.getString(zA0Q ? 1 : 0);
        Intent intent3 = this.A00;
        if (intent3 == null) {
            intent3 = new Intent();
            this.A00 = intent3;
        }
        intent3.setAction(string3);
        String string4 = typedArrayObtainAttributes.getString(2);
        if (string4 != null) {
            Uri uri = Uri.parse(AbstractC50866Og1.A0o(context, string4));
            Intent intent4 = this.A00;
            if (intent4 == null) {
                intent4 = new Intent();
                this.A00 = intent4;
            }
            intent4.setData(uri);
        }
        String string5 = typedArrayObtainAttributes.getString(3);
        this.A01 = string5 != null ? AbstractC50866Og1.A0o(context, string5) : null;
        typedArrayObtainAttributes.recycle();
    }

    @Override // p000X.AbstractC53780Qb1
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C51511OuW) && super.equals(obj)) {
                Intent intent = this.A00;
                C51511OuW c51511OuW = (C51511OuW) obj;
                Intent intent2 = c51511OuW.A00;
                if (intent == null ? intent2 == null : intent.filterEquals(intent2)) {
                    if (C24750yX.areEqual(this.A01, c51511OuW.A01)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC53780Qb1
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        Intent intent = this.A00;
        return ((iHashCode + (intent != null ? intent.filterHashCode() : 0)) * 31) + AbstractC50863Ofy.A0E(this.A01);
    }

    @Override // p000X.AbstractC53780Qb1
    public String toString() {
        String action;
        Intent intent = this.A00;
        ComponentName component = intent != null ? intent.getComponent() : null;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(super.toString());
        if (component == null) {
            Intent intent2 = this.A00;
            if (intent2 != null && (action = intent2.getAction()) != null) {
                sbA0k.append(" action=");
            }
            return C24750yX.A03(sbA0k);
        }
        sbA0k.append(" class=");
        action = component.getClassName();
        sbA0k.append(action);
        return C24750yX.A03(sbA0k);
    }
}
