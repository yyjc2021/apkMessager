package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import java.util.Iterator;

/* renamed from: X.0fm */
/* loaded from: classes.dex */
public abstract class AbstractC15710fm implements InterfaceC15950gF {
    public final C10C A00;
    public final C15460fJ A01;
    public final InterfaceC16100gU A02;
    public final AbstractC18500mL A03;

    @Override // p000X.InterfaceC15950gF
    public boolean Bd4(Context context, Uri uri) {
        Intent intentA01 = A01(context, uri);
        if (intentA01 == null) {
            return false;
        }
        return this.A00.A0F(null).A0B(context, intentA01);
    }

    public static AbstractC18500mL A00() {
        C14000cq c14000cq = new C14000cq();
        c14000cq.A01(AbstractC14510di.A01);
        c14000cq.A00 = true;
        return c14000cq.A00();
    }

    public Intent A01(Context context, Uri uri) {
        Intent intentDJr;
        if (!this.A03.A01(uri) || (intentDJr = this.A02.DJr(context, uri)) == null) {
            return null;
        }
        C15460fJ c15460fJ = this.A01;
        Bundle extras = intentDJr.getExtras();
        if (extras != null) {
            Iterator it = c15460fJ.A00.iterator();
            while (it.hasNext()) {
                extras.remove(AnonymousClass001.A0h(it));
            }
        }
        int flags = intentDJr.getFlags();
        Iterator it2 = c15460fJ.A01.iterator();
        while (it2.hasNext()) {
            flags &= AnonymousClass001.A01(it2.next()) ^ (-1);
        }
        Intent intentCloneFilter = intentDJr.cloneFilter();
        if (extras != null) {
            intentCloneFilter.putExtras(extras);
        }
        intentCloneFilter.addFlags(flags);
        return intentCloneFilter;
    }

    public AbstractC15710fm(C10C c10c, C15460fJ c15460fJ, InterfaceC16100gU interfaceC16100gU, AbstractC18500mL abstractC18500mL) {
        this.A00 = c10c;
        this.A01 = c15460fJ;
        this.A03 = abstractC18500mL;
        this.A02 = interfaceC16100gU;
    }
}
