package p000X;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TFB {
    public long A02;
    public final SparseLongArray A04 = new SparseLongArray();
    public final SparseBooleanArray A03 = new SparseBooleanArray();
    public final List A05 = AnonymousClass001.A0t();
    public int A01 = -1;
    public int A00 = -1;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C57124Set A00(MotionEvent motionEvent, U9E u9e) {
        boolean z;
        int i;
        long jValueAt;
        long jBeg;
        int toolType;
        int i2;
        int historySize;
        int i3;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 3 || actionMasked == 4) {
            this.A04.clear();
            this.A03.clear();
            return null;
        }
        if (motionEvent.getPointerCount() == 1) {
            int toolType2 = motionEvent.getToolType(0);
            int source = motionEvent.getSource();
            if (toolType2 != this.A01 || source != this.A00) {
                this.A01 = toolType2;
                this.A00 = source;
                this.A03.clear();
                this.A04.clear();
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0 || actionMasked2 == 5) {
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            SparseLongArray sparseLongArray = this.A04;
            if (sparseLongArray.indexOfKey(pointerId) < 0) {
                long j = this.A02;
                this.A02 = 1 + j;
                sparseLongArray.put(pointerId, j);
                if (motionEvent.getToolType(actionIndex) == 3) {
                    this.A03.put(pointerId, true);
                }
            }
        } else if (actionMasked2 == 9) {
            int pointerId2 = motionEvent.getPointerId(0);
            SparseLongArray sparseLongArray2 = this.A04;
            if (sparseLongArray2.indexOfKey(pointerId2) < 0) {
                long j2 = this.A02;
                this.A02 = 1 + j2;
                sparseLongArray2.put(pointerId2, j2);
            }
        }
        if (actionMasked == 9 || actionMasked == 7) {
            z = true;
        } else {
            z = false;
            if (actionMasked == 10) {
            }
        }
        boolean zA1P = AnonymousClass001.A1P(actionMasked, 8);
        if (z) {
            this.A03.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        }
        int actionIndex2 = actionMasked != 1 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        List list = this.A05;
        list.clear();
        int pointerCount = motionEvent.getPointerCount();
        int i4 = 0;
        while (i4 < pointerCount) {
            boolean z2 = (z || i4 == actionIndex2 || (zA1P && motionEvent.getButtonState() == 0)) ? false : true;
            int pointerId3 = motionEvent.getPointerId(i4);
            SparseLongArray sparseLongArray3 = this.A04;
            int iIndexOfKey = sparseLongArray3.indexOfKey(pointerId3);
            if (iIndexOfKey >= 0) {
                jValueAt = sparseLongArray3.valueAt(iIndexOfKey);
            } else {
                jValueAt = this.A02;
                this.A02 = 1 + jValueAt;
                sparseLongArray3.put(pointerId3, jValueAt);
            }
            float pressure = motionEvent.getPressure(i4);
            long jA0H = (AbstractC56224RyX.A0H(motionEvent.getY(i4)) & KeyPairVersion.UINT32MAX) | (AbstractC56224RyX.A0H(motionEvent.getX(i4)) << 32);
            long jA0S = AbstractC56226RyZ.A0S(AbstractC36439HSu.A01(jA0H), AbstractC56224RyX.A04(KeyPairVersion.UINT32MAX, jA0H));
            if (i4 == 0) {
                jBeg = AbstractC56226RyZ.A0T(motionEvent.getRawX(), motionEvent.getRawY());
            } else if (Build.VERSION.SDK_INT >= 29) {
                jBeg = AbstractC52895PvJ.A00(motionEvent, i4);
            } else {
                jBeg = u9e.Beg(jA0H);
                toolType = motionEvent.getToolType(i4);
                if (toolType == 0) {
                    i2 = 0;
                } else if (toolType == 1) {
                    i2 = 1;
                } else if (toolType == 2) {
                    i2 = 3;
                } else if (toolType != 3) {
                    i2 = 4;
                    if (toolType != 4) {
                    }
                } else {
                    i2 = 2;
                }
                ArrayList arrayListA0u = AnonymousClass001.A0u(motionEvent.getHistorySize());
                historySize = motionEvent.getHistorySize();
                for (i3 = 0; i3 < historySize; i3++) {
                    float historicalX = motionEvent.getHistoricalX(i4, i3);
                    float historicalY = motionEvent.getHistoricalY(i4, i3);
                    if ((Float.floatToRawIntBits(historicalX) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(historicalY) & Integer.MAX_VALUE) < 2139095040) {
                        long jA0R = AbstractC56226RyZ.A0R(historicalX, historicalY);
                        long historicalEventTime = motionEvent.getHistoricalEventTime(i3);
                        C57250Sjf c57250Sjf = new C57250Sjf();
                        c57250Sjf.A02 = historicalEventTime;
                        c57250Sjf.A01 = jA0R;
                        c57250Sjf.A00 = 0L;
                        c57250Sjf.A00 = jA0R;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0u.add(c57250Sjf);
                    }
                }
                long jA0R2 = motionEvent.getActionMasked() != 8 ? AbstractC56226RyZ.A0R(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f) : 0L;
                boolean z3 = this.A03.get(motionEvent.getPointerId(i4), false);
                long eventTime = motionEvent.getEventTime();
                C57328SlS c57328SlS = new C57328SlS();
                c57328SlS.A02 = jValueAt;
                c57328SlS.A07 = eventTime;
                c57328SlS.A05 = jBeg;
                c57328SlS.A04 = jA0H;
                c57328SlS.A0A = z2;
                c57328SlS.A00 = pressure;
                c57328SlS.A01 = i2;
                c57328SlS.A09 = z3;
                c57328SlS.A08 = arrayListA0u;
                c57328SlS.A06 = jA0R2;
                c57328SlS.A03 = jA0S;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                list.add(c57328SlS);
                i4++;
            }
            jA0H = u9e.Cu6(jBeg);
            toolType = motionEvent.getToolType(i4);
            if (toolType == 0) {
            }
            ArrayList arrayListA0u2 = AnonymousClass001.A0u(motionEvent.getHistorySize());
            historySize = motionEvent.getHistorySize();
            while (i3 < historySize) {
            }
            if (motionEvent.getActionMasked() != 8) {
            }
            boolean z32 = this.A03.get(motionEvent.getPointerId(i4), false);
            long eventTime2 = motionEvent.getEventTime();
            C57328SlS c57328SlS2 = new C57328SlS();
            c57328SlS2.A02 = jValueAt;
            c57328SlS2.A07 = eventTime2;
            c57328SlS2.A05 = jBeg;
            c57328SlS2.A04 = jA0H;
            c57328SlS2.A0A = z2;
            c57328SlS2.A00 = pressure;
            c57328SlS2.A01 = i2;
            c57328SlS2.A09 = z32;
            c57328SlS2.A08 = arrayListA0u2;
            c57328SlS2.A06 = jA0R2;
            c57328SlS2.A03 = jA0S;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            list.add(c57328SlS2);
            i4++;
        }
        int actionMasked3 = motionEvent.getActionMasked();
        if (actionMasked3 == 1 || actionMasked3 == 6) {
            int pointerId4 = motionEvent.getPointerId(motionEvent.getActionIndex());
            SparseBooleanArray sparseBooleanArray = this.A03;
            if (!sparseBooleanArray.get(pointerId4, false)) {
                this.A04.delete(pointerId4);
                sparseBooleanArray.delete(pointerId4);
            }
        }
        SparseLongArray sparseLongArray4 = this.A04;
        if (sparseLongArray4.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray4.size() - 1; -1 < size; size--) {
                int iKeyAt = sparseLongArray4.keyAt(size);
                int pointerCount2 = motionEvent.getPointerCount();
                while (true) {
                    if (i >= pointerCount2) {
                        sparseLongArray4.removeAt(size);
                        this.A03.delete(iKeyAt);
                        break;
                    }
                    i = motionEvent.getPointerId(i) != iKeyAt ? i + 1 : 0;
                }
            }
        }
        motionEvent.getEventTime();
        C57124Set c57124Set = new C57124Set();
        c57124Set.A01 = list;
        c57124Set.A00 = motionEvent;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57124Set;
    }
}
