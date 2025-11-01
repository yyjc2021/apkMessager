package p000X;

import android.content.Intent;
import android.net.Uri;
import com.facebook.base.fragment.NavigableFragment;
import com.facebook.bugreporter.ConstBugReporterConfig;
import com.facebook.bugreporter.activity.BugReportActivity;
import com.facebook.bugreporter.activity.bugreport.BugReportFragment;
import com.facebook.bugreporter.activity.categorylist.CategoryInfo;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import com.meta.flytrap.attachment.model.AttachmentCounter;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaSource;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.NfG */
/* loaded from: classes9.dex */
public final class C49026NfG implements InterfaceC50504OVv {
    public final /* synthetic */ BugReportActivity A00;

    public C49026NfG(BugReportActivity bugReportActivity) {
        this.A00 = bugReportActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC50504OVv
    public void C5p(Intent intent, NavigableFragment navigableFragment) {
        Integer num;
        BugReportActivity bugReportActivity = this.A00;
        AbstractC44811L6q.A0z((C28291Dn) bugReportActivity.A09.get(), "com.facebook.bugreporter.BUG_REPORT_FLOW_FINISHED_ACTION");
        if (intent == null) {
            BugReportActivity.A1B(bugReportActivity, false);
            return;
        }
        if (intent.hasExtra("isSendClickedFlag")) {
            BugReportActivity.A1B(bugReportActivity, intent.getBooleanExtra("isSendClickedFlag", false));
            return;
        }
        if (intent.hasExtra("user_description")) {
            bugReportActivity.A03.A0X = intent.getStringExtra("user_description");
        }
        if (intent.hasExtra("to_be_doodle_image_attachment")) {
            bugReportActivity.A04 = (BugReportAttachment) intent.getParcelableExtra("to_be_doodle_image_attachment");
        }
        if (intent.hasExtra("doodled_image_uri")) {
            Uri uri = (Uri) intent.getParcelableExtra("doodled_image_uri");
            C48677NGu c48677NGu = bugReportActivity.A03;
            if (c48677NGu != null && uri != null && uri != Uri.EMPTY && bugReportActivity.A04 != null) {
                if (c48677NGu.A01().contains(bugReportActivity.A04)) {
                    C48677NGu c48677NGu2 = bugReportActivity.A03;
                    BugReportAttachment bugReportAttachment = bugReportActivity.A04;
                    C24750yX.A0G(bugReportAttachment, 0);
                    List list = c48677NGu2.A0w;
                    bugReportActivity.A00 = list == null ? -1 : list.indexOf(bugReportAttachment);
                    BugReportAttachmentMediaType bugReportAttachmentMediaType = BugReportAttachmentMediaType.A04;
                    BugReportAttachmentMediaSource bugReportAttachmentMediaSource = BugReportAttachmentMediaSource.A03;
                    C47R[] c47rArr = BugReportAttachment.A05;
                    BugReportAttachment bugReportAttachmentA00 = BugReportAttachment.Companion.A00(uri, bugReportAttachmentMediaSource, bugReportAttachmentMediaType, "BugReporterFb4aDoodleImageFragment");
                    if (bugReportAttachmentA00 != null) {
                        C48677NGu c48677NGu3 = bugReportActivity.A03;
                        BugReportAttachment bugReportAttachment2 = bugReportActivity.A04;
                        C24750yX.A0G(bugReportAttachment2, 0);
                        BugReportAttachmentMediaSource bugReportAttachmentMediaSource2 = bugReportAttachment2.A00;
                        C24750yX.A0G(bugReportAttachmentMediaSource2, 0);
                        c48677NGu3.A0G.A00.add(bugReportAttachmentMediaSource2);
                        BugReportAttachmentMediaSource bugReportAttachmentMediaSource3 = bugReportAttachmentA00.A00;
                        C24750yX.A0G(bugReportAttachmentMediaSource3, 0);
                        c48677NGu3.A0F.A00.add(bugReportAttachmentMediaSource3);
                        List list2 = c48677NGu3.A0w;
                        if (list2 != null) {
                            int size = list2.size();
                            int i = 0;
                            while (true) {
                                if (i >= size) {
                                    break;
                                }
                                List list3 = c48677NGu3.A0w;
                                C24750yX.A0F(list3);
                                if (C24750yX.areEqual(list3.get(i), bugReportAttachment2)) {
                                    if (i == 0) {
                                        C48677NGu.A00(c48677NGu3);
                                    }
                                    List list4 = c48677NGu3.A0w;
                                    C24750yX.A0F(list4);
                                    list4.set(i, bugReportAttachmentA00);
                                } else {
                                    i++;
                                }
                            }
                        }
                    }
                }
                bugReportActivity.A04 = null;
            }
            BugReportActivity.A1D(bugReportActivity, C0RG.A00, false, true, true);
            return;
        }
        if (intent.hasExtra("privacy_decision")) {
            bugReportActivity.A03.A0K = Boolean.valueOf(intent.getBooleanExtra("privacy_decision", false));
            ConstBugReporterConfig constBugReporterConfig = bugReportActivity.A02;
            if (constBugReporterConfig == null || constBugReporterConfig.A00.size() <= 1) {
                ConstBugReporterConfig constBugReporterConfig2 = bugReportActivity.A02;
                if (constBugReporterConfig2 != null) {
                    String strValueOf = String.valueOf(((CategoryInfo) constBugReporterConfig2.A00.get(0)).A00);
                    C48677NGu c48677NGu4 = bugReportActivity.A03;
                    c48677NGu4.A0R = strValueOf;
                    c48677NGu4.A0U = bugReportActivity.A02.A04;
                }
            } else {
                FN1 fn1 = bugReportActivity.A03.A0B;
                if (fn1 == null) {
                    fn1 = FN1.A08;
                }
                if (BugReportActivity.A1C(bugReportActivity, fn1)) {
                    C48677NGu c48677NGu5 = bugReportActivity.A03;
                    ConstBugReporterConfig constBugReporterConfig3 = bugReportActivity.A02;
                    AnonymousClass066.A00(constBugReporterConfig3);
                    c48677NGu5.A0U = constBugReporterConfig3.A04;
                    bugReportActivity.A03.A0R = "100977986739334";
                } else {
                    num = C0RG.A0Y;
                }
            }
            num = C0RG.A00;
        } else if (intent.hasExtra("issue_category")) {
            bugReportActivity.A03.A0j = intent.getStringExtra("issue_category");
            num = C0RG.A00;
        } else if (intent.hasExtra("has_sub_categories")) {
            bugReportActivity.A05 = intent.getStringExtra("has_sub_categories");
            bugReportActivity.A06 = intent.getStringExtra("sub_category_title");
            num = C0RG.A0Y;
        } else {
            if (!intent.hasExtra("wp4a_related_tasks")) {
                if (navigableFragment instanceof BugReportFragment) {
                    String stringExtra = intent.getStringExtra("bug_desc");
                    if (!Platform.stringIsNullOrEmpty(stringExtra)) {
                        bugReportActivity.A03.A0X = stringExtra;
                    }
                    ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("bug_shots");
                    if (parcelableArrayListExtra != null) {
                        bugReportActivity.A03.A0w = AnonymousClass001.A0v(ImmutableList.copyOf((Collection) parcelableArrayListExtra));
                    }
                    AttachmentCounter attachmentCounter = (AttachmentCounter) intent.getParcelableExtra("bug_screenshots_added_counter");
                    if (attachmentCounter != null) {
                        bugReportActivity.A03.A0F = attachmentCounter;
                    }
                    AttachmentCounter attachmentCounter2 = (AttachmentCounter) intent.getParcelableExtra("bug_screenshots_removed_counter");
                    if (attachmentCounter2 != null) {
                        bugReportActivity.A03.A0G = attachmentCounter2;
                        return;
                    }
                    return;
                }
                boolean booleanExtra = intent.getBooleanExtra("retry", false);
                String stringExtra2 = intent.getStringExtra("related_task_title");
                String stringExtra3 = intent.getStringExtra("related_task_number");
                if (stringExtra2 != null && stringExtra3 != null) {
                    C48677NGu c48677NGu6 = bugReportActivity.A03;
                    c48677NGu6.A0M = stringExtra2;
                    c48677NGu6.A0L = stringExtra3;
                }
                if (!booleanExtra) {
                    String stringExtra4 = intent.getStringExtra("category_id");
                    bugReportActivity.A03.A0R = stringExtra4 != null ? stringExtra4 : "100977986739334";
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("bug_reporter_suggested_product_did_show", intent.getBooleanExtra("suggested_pabu_shown", false) ? "true" : "false");
                    mapA0w.put("bug_reporter_suggested_product_used", intent.getBooleanExtra("suggested_pabu_used", false) ? "true" : "false");
                    mapA0w.put("bug_reporter_product_area_search_used", intent.getBooleanExtra("suggested_pabu_search_used", false) ? "true" : "false");
                    bugReportActivity.A03.A05(mapA0w);
                }
                BugReportActivity.A1D(bugReportActivity, C0RG.A00, booleanExtra, true, false);
                return;
            }
            bugReportActivity.A03.A0R = intent.getStringExtra("category_id");
            num = C0RG.A0j;
        }
        BugReportActivity.A1D(bugReportActivity, num, false, true, false);
    }

    @Override // p000X.InterfaceC50504OVv
    public boolean COa() {
        this.A00.onBackPressed();
        return true;
    }
}
