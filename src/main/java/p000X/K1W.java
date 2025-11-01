package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.view.MenuItem;
import android.widget.PopupMenu;

/* loaded from: classes8.dex */
public final class K1W implements PopupMenu.OnMenuItemClickListener {
    public final /* synthetic */ C137236bs A00;
    public final /* synthetic */ EBO A01;

    public K1W(C137236bs c137236bs, EBO ebo) {
        this.A00 = c137236bs;
        this.A01 = ebo;
    }

    public static final boolean A00(C137236bs c137236bs, EBO ebo, boolean z) {
        ClipboardManager clipboardManager;
        CharSequence charSequenceSubSequence;
        CharSequence text = ebo.getText();
        if (text.length() != 0) {
            C7sY c7sYBCr = ebo.BCr();
            int i = c7sYBCr.A00;
            int i2 = c7sYBCr.A01;
            if (i2 < 0 || i2 >= i) {
                c7sYBCr = new C7sY(0, text.length());
                ebo.D4U(0, c7sYBCr.A00);
            }
            int i3 = c7sYBCr.A01;
            int i4 = c7sYBCr.A00;
            CharSequence charSequenceSubSequence2 = text.subSequence(i3, i4);
            Object systemService = c137236bs.A00.getSystemService("clipboard");
            if ((systemService instanceof ClipboardManager) && (clipboardManager = (ClipboardManager) systemService) != null) {
                clipboardManager.setPrimaryClip(ClipData.newPlainText(charSequenceSubSequence2, charSequenceSubSequence2));
                if (z) {
                    if (i4 < i3) {
                        throw new IndexOutOfBoundsException(AbstractC10760Rg.A0q("End index (", ") is less than start index (", ").", i4, i3));
                    }
                    if (i4 == i3) {
                        charSequenceSubSequence = text.subSequence(0, text.length());
                    } else {
                        StringBuilder sb = new StringBuilder(text.length() - (i4 - i3));
                        sb.append(text, 0, i3);
                        sb.append(text, i4, text.length());
                        charSequenceSubSequence = sb;
                    }
                    ebo.D5L(charSequenceSubSequence);
                    ebo.D4U(i3, i3);
                }
            }
        }
        return false;
    }

    @Override // android.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        ClipData primaryClip;
        ClipData.Item itemAt;
        CharSequence text;
        int itemId = menuItem.getItemId();
        if (itemId == JEM.A00(C0RG.A00)) {
            return A00(this.A00, this.A01, false);
        }
        if (itemId == JEM.A00(C0RG.A01)) {
            return A00(this.A00, this.A01, true);
        }
        if (itemId == JEM.A00(C0RG.A0C)) {
            EBO ebo = this.A01;
            ebo.D4U(0, ebo.getText().length());
            return true;
        }
        if (itemId == JEM.A00(C0RG.A0N)) {
            C137236bs c137236bs = this.A00;
            EBO ebo2 = this.A01;
            Object systemService = c137236bs.A00.getSystemService("clipboard");
            ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
            if (clipboardManager != null && (primaryClip = clipboardManager.getPrimaryClip()) != null && (itemAt = primaryClip.getItemAt(0)) != null && (text = itemAt.getText()) != null && text.length() != 0) {
                CharSequence text2 = ebo2.getText();
                if (text2.length() == 0) {
                    ebo2.A7k(text);
                    ebo2.D4U(text.length(), text.length());
                    return true;
                }
                C7sY c7sYBCr = ebo2.BCr();
                int i = c7sYBCr.A01;
                int i2 = c7sYBCr.A00;
                if (i >= 0 && i < i2) {
                    ebo2.D5L(AbstractC18130li.A0K(text2, text, i, i2));
                    int length = i + text.length();
                    ebo2.D4U(length, length);
                    return false;
                }
                ebo2.A7k(text);
            }
        }
        return false;
    }
}
