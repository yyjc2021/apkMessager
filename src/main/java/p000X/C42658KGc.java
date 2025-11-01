package p000X;

import android.content.ContentResolver;
import android.content.Intent;
import android.database.Cursor;
import android.provider.ContactsContract;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.ipc.model.FacebookPhonebookContact;
import com.facebook.maps.GenericMapsFragment;
import com.facebook.runtimepermissions.RequestPermissionsActivity;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.KGc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42658KGc implements InterfaceC44533KyF {

    /* renamed from: $t */
    public final int f2415$t;
    public final Object A00;

    public C42658KGc(Object obj, int i) {
        this.f2415$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsCheckCanceled() {
        switch (this.f2415$t) {
            case 2:
                ((InterfaceC44533KyF) this.A00).onPermissionsCheckCanceled();
                break;
            case 3:
                InterfaceC09350Kg interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
                C38820IaZ c38820IaZ = new C38820IaZ();
                c38820IaZ.A00 = "permission check canceled";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC09350Kg.resumeWith(c38820IaZ);
                break;
            case 4:
                FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) this.A00;
                fbFragmentActivity.setResult(0);
                fbFragmentActivity.finish();
                break;
        }
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        ArrayList arrayListA0v;
        switch (this.f2415$t) {
            case 0:
                GenericMapsFragment genericMapsFragment = (GenericMapsFragment) this.A00;
                if (genericMapsFragment.A01.A04() == C0RG.A0N) {
                    genericMapsFragment.A03.A1Q(new C42521KAt(genericMapsFragment, 1));
                    return;
                }
                return;
            case 1:
                ((C8BY) C273418w.A0D(((C176138Kc) this.A00).A08)).A0j(C0RG.A00, AbstractC165597oP.A00(434));
                return;
            case 2:
                ((InterfaceC44533KyF) this.A00).onPermissionsGranted();
                return;
            case 3:
                C41591Jk7 c41591Jk7 = (C41591Jk7) AbstractC272018e.A05(131510);
                if (c41591Jk7.A01.A08(AnonymousClass000.A00(0))) {
                    String strA00 = AnonymousClass000.A00(45);
                    String[] strArr = {"contact_id", "data1"};
                    String[] strArr2 = {"contact_id", "data1"};
                    ContentResolver contentResolver = c41591Jk7.A00;
                    Cursor cursorA01 = C09J.A01(contentResolver, ContactsContract.Contacts.CONTENT_URI, null, null, new String[]{"_id", strA00}, null, -610987402);
                    HashMap mapA0w = AnonymousClass001.A0w();
                    if (cursorA01 != null) {
                        try {
                            int columnIndex = cursorA01.getColumnIndex("_id");
                            int columnIndex2 = cursorA01.getColumnIndex(strA00);
                            int columnIndex3 = cursorA01.getColumnIndex("photo_uri");
                            while (cursorA01.moveToNext()) {
                                long j = cursorA01.getLong(columnIndex);
                                Long lValueOf = Long.valueOf(j);
                                String string = cursorA01.getString(columnIndex2);
                                if (columnIndex3 != -1) {
                                    cursorA01.getString(columnIndex3);
                                }
                                mapA0w.put(lValueOf, new FacebookPhonebookContact(string, AnonymousClass001.A0t(), AnonymousClass001.A0t(), j));
                                Preconditions.checkNotNull((FacebookPhonebookContact) mapA0w.get(lValueOf));
                            }
                            cursorA01.close();
                        } finally {
                        }
                    }
                    cursorA01 = C09J.A01(contentResolver, ContactsContract.CommonDataKinds.Email.CONTENT_URI, null, null, strArr2, null, 1801481833);
                    if (cursorA01 != null) {
                        try {
                            int columnIndex4 = cursorA01.getColumnIndex("contact_id");
                            int columnIndex5 = cursorA01.getColumnIndex("data1");
                            while (cursorA01.moveToNext()) {
                                Long lValueOf2 = Long.valueOf(cursorA01.getLong(columnIndex4));
                                String string2 = cursorA01.getString(columnIndex5);
                                if (mapA0w.containsKey(lValueOf2)) {
                                    ((FacebookPhonebookContact) mapA0w.get(lValueOf2)).A00.add(string2);
                                }
                            }
                            cursorA01.close();
                        } finally {
                        }
                    }
                    cursorA01 = C09J.A01(contentResolver, ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, null, strArr, null, 78711958);
                    if (cursorA01 != null) {
                        try {
                            int columnIndex6 = cursorA01.getColumnIndex("contact_id");
                            int columnIndex7 = cursorA01.getColumnIndex("data1");
                            while (cursorA01.moveToNext()) {
                                Long lValueOf3 = Long.valueOf(cursorA01.getLong(columnIndex6));
                                String string3 = cursorA01.getString(columnIndex7);
                                if (mapA0w.containsKey(lValueOf3)) {
                                    ((FacebookPhonebookContact) mapA0w.get(lValueOf3)).A01.add(string3);
                                }
                            }
                        } finally {
                        }
                    }
                    arrayListA0v = AnonymousClass001.A0v(mapA0w.values());
                } else {
                    arrayListA0v = AnonymousClass001.A0t();
                }
                if (arrayListA0v.size() > 1) {
                    C0VB.A02(arrayListA0v, new C50913Ogt(10));
                }
                InterfaceC09350Kg interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
                C5b c5b = new C5b();
                c5b.A00 = arrayListA0v;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC09350Kg.resumeWith(c5b);
                return;
            default:
                HashMap mapA0w2 = AnonymousClass001.A0w();
                RequestPermissionsActivity requestPermissionsActivity = (RequestPermissionsActivity) this.A00;
                RequestPermissionsActivity.A1A(AbstractC93734aB.A10(), mapA0w2, requestPermissionsActivity.A01);
                Intent intent = new Intent();
                intent.putExtra("extra_permission_results", mapA0w2);
                requestPermissionsActivity.setResult(-1, intent);
                requestPermissionsActivity.finish();
                return;
        }
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsNotGranted(String[] strArr, String[] strArr2) {
        switch (this.f2415$t) {
            case 2:
                ((InterfaceC44533KyF) this.A00).onPermissionsNotGranted(strArr, strArr2);
                break;
            case 3:
                InterfaceC09350Kg interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
                C38820IaZ c38820IaZ = new C38820IaZ();
                c38820IaZ.A00 = "permission not granted";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC09350Kg.resumeWith(c38820IaZ);
                break;
            case 4:
                HashMap mapA0w = AnonymousClass001.A0w();
                RequestPermissionsActivity requestPermissionsActivity = (RequestPermissionsActivity) this.A00;
                RequestPermissionsActivity.A1A(AbstractC93734aB.A10(), mapA0w, requestPermissionsActivity.A01);
                RequestPermissionsActivity.A1A(AbstractC36436HSr.A0m(), mapA0w, strArr);
                RequestPermissionsActivity.A1A(AbstractC22354AkF.A0s(), mapA0w, strArr2);
                Intent intent = new Intent();
                intent.putExtra("extra_permission_results", mapA0w);
                requestPermissionsActivity.setResult(-1, intent);
                requestPermissionsActivity.finish();
                break;
        }
    }
}
