package p000X;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.5vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C125725vt {
    public int A00;
    public ArrayList A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final PendingIntent A06;
    public final Bundle A07;
    public final IconCompat A08;
    public final CharSequence A09;

    public C125725vt(PendingIntent pendingIntent, CharSequence charSequence, int i) {
        IconCompat iconCompatA00 = i != 0 ? IconCompat.A00(null, "", i) : null;
        Bundle bundleA0G = C18N.A0G();
        this.A02 = true;
        this.A05 = true;
        this.A08 = iconCompatA00;
        this.A09 = C1518078k.A02(charSequence);
        this.A06 = pendingIntent;
        this.A07 = bundleA0G;
        this.A01 = null;
        this.A02 = true;
        this.A00 = 0;
        this.A05 = true;
        this.A04 = false;
        this.A03 = false;
    }

    public static C125725vt A00(Notification.Action action) {
        C125725vt c125725vt;
        int length;
        if (action.getIcon() != null) {
            Icon icon = action.getIcon();
            c125725vt = new C125725vt(action.actionIntent, (icon.getType() == 2 && icon.getResId() == 0) ? null : AbstractC122055ou.A01(icon), action.title);
        } else {
            c125725vt = new C125725vt(action.actionIntent, action.title, action.icon);
        }
        RemoteInput[] remoteInputs = action.getRemoteInputs();
        if (remoteInputs != null && (length = remoteInputs.length) != 0) {
            int i = 0;
            do {
                RemoteInput remoteInput = remoteInputs[i];
                String resultKey = remoteInput.getResultKey();
                HashSet hashSetA0x = AnonymousClass001.A0x();
                Bundle bundleA0G = C18N.A0G();
                if (resultKey == null) {
                    throw new IllegalArgumentException("Result key can't be null");
                }
                CharSequence label = remoteInput.getLabel();
                CharSequence[] choices = remoteInput.getChoices();
                boolean allowFreeFormInput = remoteInput.getAllowFreeFormInput();
                Bundle extras = remoteInput.getExtras();
                if (extras != null) {
                    bundleA0G.putAll(extras);
                }
                Set<String> allowedDataTypes = remoteInput.getAllowedDataTypes();
                if (allowedDataTypes != null) {
                    Iterator<String> it = allowedDataTypes.iterator();
                    while (it.hasNext()) {
                        AbstractC93734aB.A1a(hashSetA0x, it);
                    }
                }
                c125725vt.A03(new C125745vv(bundleA0G, label, resultKey, hashSetA0x, choices, Build.VERSION.SDK_INT >= 29 ? AbstractC1285263r.A00(remoteInput) : 0, allowFreeFormInput));
                i++;
            } while (i < length);
        }
        c125725vt.A02 = action.getAllowGeneratedReplies();
        c125725vt.A00 = action.getSemanticAction();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            c125725vt.A04 = C7TX.A00(action);
            if (i2 >= 31) {
                c125725vt.A03 = C7TY.A00(action);
            }
        }
        Bundle extras2 = action.getExtras();
        if (extras2 != null) {
            c125725vt.A07.putAll(extras2);
        }
        return c125725vt;
    }

    public C125735vu A01() {
        CharSequence[] charSequenceArr;
        if (this.A04 && this.A06 == null) {
            throw AnonymousClass001.A0R("Contextual Actions must contain a valid PendingIntent");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.A01;
        if (arrayList3 != null) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                C125745vv c125745vv = (C125745vv) it.next();
                if (c125745vv.A05 || (!((charSequenceArr = c125745vv.A06) == null || charSequenceArr.length == 0) || c125745vv.A04.isEmpty())) {
                    arrayList2.add(c125745vv);
                } else {
                    arrayList.add(c125745vv);
                }
            }
        }
        C125745vv[] c125745vvArr = arrayList.isEmpty() ? null : (C125745vv[]) arrayList.toArray(new C125745vv[arrayList.size()]);
        return new C125735vu(this.A06, this.A07, this.A08, this.A09, arrayList2.isEmpty() ? null : (C125745vv[]) arrayList2.toArray(new C125745vv[arrayList2.size()]), c125745vvArr, this.A00, this.A02, this.A05, this.A04, this.A03);
    }

    public void A02(InterfaceC161127gc interfaceC161127gc) {
        C1285063p c1285063p = (C1285063p) interfaceC161127gc;
        Bundle bundleA0G = C18N.A0G();
        int i = c1285063p.A00;
        if (i != 1) {
            bundleA0G.putInt("flags", i);
        }
        CharSequence charSequence = c1285063p.A03;
        if (charSequence != null) {
            bundleA0G.putCharSequence("inProgressLabel", charSequence);
        }
        CharSequence charSequence2 = c1285063p.A02;
        if (charSequence2 != null) {
            bundleA0G.putCharSequence("confirmLabel", charSequence2);
        }
        CharSequence charSequence3 = c1285063p.A01;
        if (charSequence3 != null) {
            bundleA0G.putCharSequence("cancelLabel", charSequence3);
        }
        this.A07.putBundle("android.wearable.EXTENSIONS", bundleA0G);
    }

    public void A03(C125745vv c125745vv) {
        ArrayList arrayListA0t = this.A01;
        if (arrayListA0t == null) {
            arrayListA0t = AnonymousClass001.A0t();
            this.A01 = arrayListA0t;
        }
        arrayListA0t.add(c125745vv);
    }

    public C125725vt(PendingIntent pendingIntent, IconCompat iconCompat, CharSequence charSequence) {
        Bundle bundle = new Bundle();
        this.A02 = true;
        this.A05 = true;
        this.A08 = iconCompat;
        this.A09 = C1518078k.A02(charSequence);
        this.A06 = pendingIntent;
        this.A07 = bundle;
        this.A01 = null;
        this.A02 = true;
        this.A00 = 0;
        this.A05 = true;
        this.A04 = false;
        this.A03 = false;
    }
}
