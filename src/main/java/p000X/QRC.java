package p000X;

import android.graphics.ImageFormat;
import android.hardware.Camera;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class QRC {
    public boolean A02;
    public int A00 = 0;
    public C53992Qki A01 = new C53992Qki(0, 0);
    public final C8F9 A03 = AbstractC50863Ofy.A0U();
    public final ArrayList A04 = AnonymousClass001.A0t();
    public final HashMap A05 = AnonymousClass001.A0w();
    public final Camera.PreviewCallback A06 = new C54115Qpb(this, 0);
    public final Camera.PreviewCallback A07 = new C54115Qpb(this, 1);

    public synchronized void A00() {
        this.A03.A00();
        this.A05.clear();
        this.A04.clear();
    }

    public synchronized void A01(Camera camera) {
        if (AbstractC36437HSs.A15() == Thread.currentThread()) {
            throw AnonymousClass001.A0T("Cannot disable listeners on the UI thread");
        }
        camera.setPreviewCallbackWithBuffer(null);
        camera.setPreviewCallback(null);
        this.A02 = false;
    }

    public synchronized void A02(Camera camera, C53992Qki c53992Qki, int i) {
        int bitsPerPixel;
        if (AbstractC36437HSs.A15() == Thread.currentThread()) {
            throw AnonymousClass001.A0T("Cannot enable listeners on the UI thread");
        }
        if (!this.A02) {
            this.A00 = i;
            if (c53992Qki == null) {
                c53992Qki = new C53992Qki(0, 0);
            }
            this.A01 = c53992Qki;
            C06D.A02(camera);
            HashMap map = this.A05;
            if (!map.isEmpty()) {
                camera.setPreviewCallback(null);
                C53992Qki c53992Qki2 = this.A01;
                try {
                    Iterator itA11 = AnonymousClass001.A11(map);
                    int i2 = 0;
                    int i3 = 0;
                    while (itA11.hasNext()) {
                        int iIntValue = ((Integer) itA11.next()).intValue();
                        if (iIntValue > i3) {
                            i3 = iIntValue;
                        }
                    }
                    if (i != 842094169) {
                        bitsPerPixel = ImageFormat.getBitsPerPixel(i) * c53992Qki2.A02 * c53992Qki2.A01;
                        if (bitsPerPixel % 8 != 0) {
                            throw AnonymousClass001.A0P("Total bits for Frame should be a multiple of 8");
                        }
                    } else {
                        int iCeil = ((int) Math.ceil(c53992Qki2.A02 / 16.0d)) * 16;
                        int iCeil2 = ((int) Math.ceil((iCeil / 2) / 16.0d)) * 16;
                        int i4 = c53992Qki2.A01;
                        bitsPerPixel = (iCeil * i4) + (((iCeil2 * i4) / 2) * 2);
                    }
                    int i5 = bitsPerPixel / 8;
                    ArrayList arrayList = this.A04;
                    if (arrayList.isEmpty()) {
                        while (i2 < i3) {
                            arrayList.add(new byte[i5]);
                            i2++;
                        }
                    } else {
                        if (((byte[]) arrayList.get(0)).length != i5) {
                            arrayList.clear();
                        }
                        int size = arrayList.size();
                        if (i3 > size) {
                            int i6 = i3 - size;
                            while (i2 < i6) {
                                arrayList.add(new byte[i5]);
                                i2++;
                            }
                        } else if (i3 < size) {
                            ArrayList arrayListA0u = AnonymousClass001.A0u(i3);
                            while (i2 < i3) {
                                arrayListA0u.add((byte[]) arrayList.get(i2));
                                i2++;
                            }
                            arrayList.clear();
                            arrayList.addAll(arrayListA0u);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        camera.addCallbackBuffer((byte[]) it.next());
                    }
                    camera.setPreviewCallbackWithBuffer(this.A07);
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                camera.setPreviewCallbackWithBuffer(null);
                camera.setPreviewCallback(this.A06);
            }
            this.A02 = true;
        }
    }
}
