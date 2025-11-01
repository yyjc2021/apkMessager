package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* renamed from: X.Gjm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35055Gjm implements InterfaceC182638if {
    public float A00;
    public int A01;
    public long A02;
    public C0M4 A03;
    public C273418w A04;
    public C273418w A05;
    public String A06;
    public boolean A07;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    @Override // p000X.InterfaceC182638if
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList AnY() throws Resources.NotFoundException {
        Resources resourcesA0C;
        int i;
        Object[] objArr;
        String string;
        ImmutableList immutableListM411of;
        String strA0l;
        long j = this.A02;
        if (j <= 0) {
            string = "";
        } else {
            Date dateA14 = ECI.A14(j);
            String strValueOf = String.valueOf(Calendar.getInstance(((C1D3) C273418w.A0D(this.A05)).A04()).get(1));
            String str = new SimpleDateFormat("yyyy", ((C1D3) C273418w.A0D(this.A05)).A04()).format(dateA14);
            if (C24750yX.areEqual(str, strValueOf)) {
                String str2 = ((C56862gg) C273418w.A0D(this.A04)).A02().format(dateA14);
                resourcesA0C = ECK.A0C(this.A03);
                i = 2132020832;
                objArr = new Object[]{str2};
            } else {
                resourcesA0C = ECK.A0C(this.A03);
                i = 2132020832;
                objArr = new Object[]{str};
            }
            string = resourcesA0C.getString(i, objArr);
            C24750yX.A0F(string);
        }
        if (this.A07) {
            int i2 = this.A01;
            Resources resources = ((Context) this.A03.get()).getResources();
            if (i2 > 0) {
                String strA0r = AbstractC22360AkL.A0r(resources, this.A01, R.plurals._name_removed__res_0x7f12002b);
                C24750yX.A0C(strA0r);
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(this.A00);
                sbA0k.append(" \u2605 ");
                strA0l = C18P.A0n(" \u00b7 ", strA0r, sbA0k);
                C24750yX.A0C(strA0l);
            } else {
                strA0l = AbstractC93744aC.A0l(resources, this.A06, 2132020833);
                if (strA0l == null) {
                    immutableListM411of = ImmutableList.m411of((Object) string);
                }
            }
            immutableListM411of = ImmutableList.m412of((Object) string, (Object) strA0l);
        }
        C24750yX.A0F(immutableListM411of);
        return immutableListM411of;
    }

    @Override // p000X.InterfaceC182638if
    public CharSequence Axk() {
        return null;
    }
}
