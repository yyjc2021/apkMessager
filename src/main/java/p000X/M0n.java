package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import com.facebook.base.activity.FbFragmentActivity;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class M0n extends AbstractC21295AGb {

    /* renamed from: $t */
    public final int f2781$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public M0n(int i, Object obj, Object obj2, Object obj3) {
        this.f2781$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = obj3;
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsCheckCanceled() {
        switch (this.f2781$t) {
            case 1:
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
                C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
                c36443HSzA0Y.A02(AbstractC48588NBe.A00(AnonymousClass001.A0t()));
                AbstractC44810L6p.A1H(new C44871L9k(c36443HSzA0Y.A00), interfaceC44543KyP, this.A00);
                break;
            case 2:
                ((InterfaceC50537OXl) this.A01).CJk();
                break;
        }
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsGranted() throws IllegalArgumentException {
        InterfaceC44543KyP interfaceC44543KyP;
        C44871L9k c44871L9k;
        C36624HaZ c36624HaZ;
        switch (this.f2781$t) {
            case 0:
                Context context = (Context) this.A01;
                C36624HaZ c36624HaZ2 = (C36624HaZ) this.A02;
                int i = 0;
                List list = ((C44871L9k) this.A00).A00;
                Object obj = list.get(0);
                if (!(obj instanceof Number)) {
                    return;
                }
                int iA01 = AnonymousClass001.A01(obj);
                synchronized (C0RC.class) {
                }
                String[] strArr = {String.valueOf(AbstractC10760Rg.A0Z(Environment.getExternalStorageDirectory().toString(), "/DCIM/Camera").toLowerCase().hashCode())};
                Uri contentUri = MediaStore.Images.Media.getContentUri("external");
                ContentResolver contentResolver = context.getContentResolver();
                String strA00 = AbstractC36434HSp.A00(283);
                C09K.A00(C0RG.A01, contentUri.getAuthority(), 0);
                Cursor cursorQuery = contentResolver.query(contentUri, new String[]{"_data"}, strA00, strArr, null);
                ArrayList arrayListA0u = AnonymousClass001.A0u(iA01);
                if (cursorQuery != null && cursorQuery.moveToFirst()) {
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
                    do {
                        String string = cursorQuery.getString(columnIndexOrThrow);
                        if (string != null) {
                            C44899LBa c44899LBa = C44899LBa.A01;
                            C18N.A1L(AbstractC44900LBb.A00(C0C4.A04(AbstractC10760Rg.A0Z("file://", string))), arrayListA0u);
                            i++;
                        }
                        if (cursorQuery.moveToNext()) {
                        }
                        cursorQuery.close();
                    } while (i < iA01);
                    cursorQuery.close();
                }
                Object obj2 = list.get(1);
                if (!(obj2 instanceof LDQ)) {
                    return;
                }
                interfaceC44543KyP = ((LDQ) obj2).A00;
                AbstractC48586NBb.A00 = c36624HaZ2;
                c44871L9k = new C44871L9k(AbstractC22355AkG.A0k(arrayListA0u).A00);
                c36624HaZ = AbstractC48586NBb.A00;
                if (c36624HaZ == null) {
                    return;
                }
                break;
            case 1:
                interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
                C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
                c36443HSzA0Y.A02(AbstractC48588NBe.A00((ArrayList) this.A02));
                c44871L9k = new C44871L9k(c36443HSzA0Y.A00);
                c36624HaZ = (C36624HaZ) this.A00;
                break;
            case 2:
                N0J n0j = (N0J) this.A00;
                Object obj3 = this.A01;
                Context context2 = n0j.A00;
                FbFragmentActivity fbFragmentActivityA0K = AbstractC44812L6r.A0K(context2);
                if (fbFragmentActivityA0K != null) {
                    Intent intentA08 = AnonymousClass001.A08(AnonymousClass000.A00(59));
                    try {
                        C0MD c0md = new C0MD();
                        C24750yX.A0G(context2, 0);
                        C0MD.A06(context2, c0md, C0XS.A03, "payments_temp_image", "bmp");
                        Uri uriA01 = c0md.A0A().A01().A01(context2, intentA08, true);
                        Intent intentCreateChooser = Intent.createChooser(new Intent(AbstractC93724aA.A00(292), MediaStore.Images.Media.EXTERNAL_CONTENT_URI), null);
                        intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intentA08});
                        C09a.A00().A06().A0A(fbFragmentActivityA0K, intentCreateChooser, 7823);
                        fbFragmentActivityA0K.A5G(new LWK(3, obj3, uriA01, fbFragmentActivityA0K, n0j));
                        return;
                    } catch (IOException | SecurityException e) {
                        C18N.A0I(n0j.A01).softReport("PaymentsMediaHelper", "Unable to create temp file for camera.", e);
                        return;
                    }
                }
                return;
            default:
                String[] strArr2 = (String[]) this.A02;
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(strArr2.length);
                for (String str : strArr2) {
                    AbstractC22356AkH.A1V(str, MI3.A04, arrayListA0u2);
                }
                ((C48332MzS) this.A01).A00(((C46968MYn) this.A00).A00(C05A.A08(arrayListA0u2)));
                return;
        }
        AbstractC36680HbT.A00(c36624HaZ, c44871L9k, interfaceC44543KyP);
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsNotGranted(String[] strArr, String[] strArr2) {
        switch (this.f2781$t) {
            case 0:
                break;
            case 1:
                boolean zA0U = C24750yX.A0U(strArr, strArr2);
                AbstractCollection abstractCollection = (AbstractCollection) this.A02;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it = abstractCollection.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!AbstractC061004r.A0I(next, strArr2) && !AbstractC061004r.A0I(next, strArr)) {
                        arrayListA0t.add(next);
                    }
                }
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
                C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
                c36443HSzA0Y.A04(AbstractC48588NBe.A00(arrayListA0t), zA0U ? 1 : 0);
                AbstractC44810L6p.A1H(new C44871L9k(c36443HSzA0Y.A00), interfaceC44543KyP, this.A00);
                break;
            case 2:
                ((InterfaceC50537OXl) this.A01).CJk();
                break;
            default:
                C24750yX.A0I(strArr, strArr2);
                ArrayList arrayListA0u = AnonymousClass001.A0u(strArr.length);
                for (String str : strArr) {
                    AbstractC22356AkH.A1V(str, MI3.A03, arrayListA0u);
                }
                Map mapA08 = C05A.A08(arrayListA0u);
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(strArr2.length);
                for (String str2 : strArr2) {
                    AbstractC22356AkH.A1V(str2, MI3.A06, arrayListA0u2);
                }
                ((C48332MzS) this.A01).A00(((C46968MYn) this.A00).A00(C05A.A05(mapA08, C05A.A08(arrayListA0u2))));
                break;
        }
    }

    public M0n(C48332MzS c48332MzS, C46968MYn c46968MYn, String[] strArr) {
        this.f2781$t = 3;
        this.A02 = strArr;
        this.A01 = c48332MzS;
        this.A00 = c46968MYn;
    }
}
