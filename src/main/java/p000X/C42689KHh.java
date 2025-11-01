package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.facebook.common.dextricks.Constants;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.KHh */
/* loaded from: classes8.dex */
public final class C42689KHh implements InterfaceC44353KvG {
    public Context A00;
    public InterfaceC76673fl A01;
    public C125455vP A02;

    private String A00(String str, int i) {
        Context context;
        int i2;
        Object[] objArrA1a;
        if (!AbstractC29281Ij.A0A(str)) {
            if (i > 0) {
                context = this.A00;
                i2 = 2132025957;
                objArrA1a = AnonymousClass001.A1a(str, i);
            }
            return context.getString(i2, objArrA1a);
        }
        str = Integer.toString(i);
        context = this.A00;
        i2 = 2132025956;
        objArrA1a = new Object[]{str};
        return context.getString(i2, objArrA1a);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x008f  */
    @Override // p000X.InterfaceC44353KvG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ StaticLayout AHL(Layout.Alignment alignment, Object obj, List list, int i, int i2, int i3) {
        String strA00;
        J53 j53 = (J53) obj;
        Preconditions.checkArgument(AnonymousClass001.A1P(list.size(), 1), "Since only one textPaint is picked, it should only include one");
        Preconditions.checkArgument(i2 == 1, "Only one line is laid out by this logic.");
        TextPaint textPaint = (TextPaint) list.get(0);
        if (j53 != null) {
            if (j53.A02 == null) {
                strA00 = j53.A01;
                if (AbstractC29281Ij.A0A(strA00)) {
                }
                return new StaticLayout(strA00, 0, strA00.length(), textPaint, Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET, alignment, 1.0f, 0.0f, false, TextUtils.TruncateAt.END, i);
            }
            List list2 = j53.A03;
            if (list2 != null && !list2.isEmpty()) {
                float f = i3;
                J75 j75A00 = this.A02.A00(textPaint, list2, null, 16384.0f, f, 1);
                List list3 = j75A00.A01;
                if (!list3.isEmpty()) {
                    strA00 = A00(C18N.A0w(list3, 0), j75A00.A00);
                    if (textPaint.measureText(strA00) > i) {
                        Context context = this.A00;
                        float fMeasureText = textPaint.measureText(C18O.A0f(context, "", 2132025956));
                        J75 j75A002 = this.A02.A00(textPaint, list2, new float[]{textPaint.measureText(context.getString(2132025957, AnonymousClass001.A1a("", 8))) - fMeasureText, textPaint.measureText(context.getString(2132025957, AnonymousClass001.A1a("", 88))) - fMeasureText}, i - fMeasureText, f, 1);
                        List list4 = j75A002.A01;
                        strA00 = A00(list4.isEmpty() ? "" : C18N.A0w(list4, 0), j75A002.A00);
                    }
                }
                return new StaticLayout(strA00, 0, strA00.length(), textPaint, Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET, alignment, 1.0f, 0.0f, false, TextUtils.TruncateAt.END, i);
            }
            AbstractC36437HSs.A1Q(this.A01);
            StringBuilder sb = new StringBuilder(200);
            sb.append("RowReceiptTextView.Data\n");
            String str = j53.A01;
            if (!AbstractC29281Ij.A0A(str)) {
                sb.append("getSimpleText ");
                sb.append(str);
                sb.append('\n');
            }
            List list5 = j53.A02;
            if (list5 != null) {
                sb.append("getRowReceiptParticipantList\n");
                Iterator it = list5.iterator();
                while (it.hasNext()) {
                    sb.append(it.next());
                    sb.append('\n');
                }
            }
            C18960nH.A03(C42689KHh.class, sb.toString());
        }
        return new StaticLayout("", 0, "".length(), textPaint, Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET, alignment, 1.0f, 0.0f, false, TextUtils.TruncateAt.END, i);
    }
}
