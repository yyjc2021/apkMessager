package p000X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.facebook.messaging.chatheads.view.ChatHeadsFullView;
import java.util.Collections;
import java.util.List;

/* renamed from: X.RzU */
/* loaded from: classes11.dex */
public final class ViewTreeObserverOnDrawListenerC56278RzU implements ViewTreeObserver.OnDrawListener {
    public final List A00 = AnonymousClass001.A0t();
    public final /* synthetic */ ChatHeadsFullView A01;

    public /* synthetic */ ViewTreeObserverOnDrawListenerC56278RzU(ChatHeadsFullView chatHeadsFullView) {
        this.A01 = chatHeadsFullView;
    }

    private void A00(View view, int i) {
        Rect rect = (Rect) this.A00.get(i);
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.offset((int) (view.getTranslationX() + 0.5f), (int) (view.getTranslationY() + 0.5f));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x000a  */
    @Override // android.view.ViewTreeObserver.OnDrawListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw() {
        FrameLayout frameLayout;
        List listEmptyList;
        ChatHeadsFullView chatHeadsFullView = this.A01;
        Integer num = chatHeadsFullView.A0A;
        if (num == null || num == C0RG.A00) {
            frameLayout = chatHeadsFullView.A0K;
            if (frameLayout.getChildCount() < 1) {
                frameLayout = chatHeadsFullView.A0K;
                listEmptyList = Collections.emptyList();
            } else {
                if (chatHeadsFullView.getResources().getConfiguration().orientation != 2) {
                    List list = this.A00;
                    if (list.size() != 1) {
                        list.clear();
                        list.add(AbstractC36435HSq.A0Y());
                    }
                    A00(frameLayout.getChildAt(frameLayout.getChildCount() - 1), 0);
                    frameLayout.setSystemGestureExclusionRects(list);
                    return;
                }
                int childCount = frameLayout.getChildCount();
                listEmptyList = this.A00;
                if (listEmptyList.size() != childCount) {
                    listEmptyList.clear();
                    for (int i = 0; i < childCount; i++) {
                        listEmptyList.add(AbstractC36435HSq.A0Y());
                    }
                }
                for (int i2 = 0; i2 < frameLayout.getChildCount(); i2++) {
                    A00(frameLayout.getChildAt(i2), i2);
                }
            }
        }
        frameLayout.setSystemGestureExclusionRects(listEmptyList);
    }
}
