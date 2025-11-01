package p000X;

import android.view.View;
import android.widget.AdapterView;

/* renamed from: X.DFi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27935DFi implements AdapterView.OnItemSelectedListener {

    /* renamed from: $t */
    public final int f1198$t;
    public final Object A00;
    public final Object A01;

    public C27935DFi(Object obj, Object obj2, int i) {
        this.f1198$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.f1198$t != 0) {
            throw AnonymousClass001.A0R("liveEditor");
        }
        if (i > 0) {
            throw AnonymousClass001.A0R("liveEditor");
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
    }
}
